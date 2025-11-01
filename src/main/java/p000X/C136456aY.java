package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.litho.LithoView;
import com.facebook.messaging.appointments.plugins.consumerbooking.titlebarbutton.ThreadTitleBarPageAppointmentButton;
import com.facebook.messaging.business.blurimages.plugins.blurimages.titlebartooltip.BlurImagesTitleBarTooltip;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.threadviewtitlebarchannelinvitebutton.ThreadViewTitleBarChannelInviteButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadview.communitychatthreadviewscrolllistener.CommunityChatThreadViewScrollListenerImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadviewbutton.plugins.notificationcontrol.implementation.NotificationControlButton;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.options.ThreadedRepliesTitleBarOptionsButtonImpl;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.subthreadlistbutton.SubThreadListButton;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.entrypoint.TASEntrypointButton;
import com.facebook.messaging.payments.plugins.core.qrscannerbutton.ThreadViewTitleBarQRScannerButtonImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.threadviewbutton.NotificationButtonImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.threadviewbutton.reportbeforejoiningbutton.ReportBeforeJoiningButtonImplementation;
import com.facebook.messaging.publicchats.plugins.threadview.threadviewbutton.sharebutton.BroadcastChannelShareButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.callrequest.implementation.BICCallRequestButton;
import com.facebook.messaging.rtc.plugins.threadviewbutton.joincall.implementation.JoinCallButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.videocalling.implementation.VideoCallingButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.voip.implementation.VoipButtonImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.implementation.ThreadSettingsButtonImplementation;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.CustomUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.MigUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6aY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136456aY implements C60G {
    public C1H4 A00;
    public ThreadKey A01;
    public NavigationTrigger A02;
    public C60U A03;
    public C181808h4 A04;
    public ThreadViewColorScheme A05;
    public UpButtonConfig A06;
    public InterfaceC78183kB A07;
    public Capabilities A08;
    public ImmutableList A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public C181828h7 A0G;
    public MontageBucketInfo A0H;
    public C182058hU A0I;
    public C53062Yh A0J;
    public ThreadThemeInfo A0K;
    public Integer A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public final C0X0 A0P;
    public final FbUserSession A0Q;
    public final AbstractC90674Kz A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C41681s6 A0f;
    public final LithoView A0g;
    public final InterfaceC141096ir A0h;
    public final C136476aa A0i;
    public final InterfaceC36401HRb A0j;
    public final C134296Sd A0k;
    public final EA0 A0l;
    public final C2BJ A0m;
    public final C2B3 A0n;
    public final C136566aj A0o;
    public final ThreadViewSurfaceOptions A0p;
    public final InterfaceC22000Adx A0q;
    public final C136496ac A0r;
    public final C136626ap A0s;
    public final C136506ad A0t;
    public final C136466aZ A0u;
    public final boolean A0v;

    public C136456aY(C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, LithoView lithoView, InterfaceC141096ir interfaceC141096ir, ThreadViewColorScheme threadViewColorScheme, ThreadViewSurfaceOptions threadViewSurfaceOptions, InterfaceC36401HRb interfaceC36401HRb, C134296Sd c134296Sd) {
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(threadViewColorScheme, 4);
        C24750yX.A0G(c134296Sd, 5);
        C24750yX.A0G(interfaceC141096ir, 6);
        C24750yX.A0G(threadViewSurfaceOptions, 7);
        C24750yX.A0G(abstractC90674Kz, 8);
        C24750yX.A0G(fbUserSession, 9);
        this.A0g = lithoView;
        this.A0P = c0x0;
        this.A0j = interfaceC36401HRb;
        this.A05 = threadViewColorScheme;
        this.A0k = c134296Sd;
        this.A0h = interfaceC141096ir;
        this.A0p = threadViewSurfaceOptions;
        this.A0R = abstractC90674Kz;
        this.A0Q = fbUserSession;
        Context context = lithoView.getContext();
        C41681s6 c41681s6 = new C41681s6(context);
        this.A0f = c41681s6;
        C24750yX.A0C(context);
        this.A0u = (C136466aZ) AbstractC272018e.A07(context, 67261);
        C136476aa c136476aa = new C136476aa(fbUserSession, context);
        this.A0i = c136476aa;
        C136496ac c136496ac = new C136496ac(this);
        this.A0r = c136496ac;
        this.A0t = new C136506ad(this);
        this.A0l = new AnonymousClass923(this, 2);
        this.A0q = new InterfaceC22000Adx() { // from class: X.6ae
            @Override // p000X.InterfaceC22000Adx
            public final void CFq(long j) {
                C136456aY c136456aY = this.A00;
                C145666r4 c145666r4 = (C145666r4) C273418w.A0D(c136456aY.A0Y);
                FbUserSession fbUserSession2 = c136456aY.A0Q;
                C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession2, EnumC143056mU.A0T);
                c34365GKbA02.A0K = C24750yX.A07(String.valueOf(j));
                c34365GKbA02.A05 = c136456aY.A01;
                c34365GKbA02.A02(c136456aY.A0P);
                ThreadKey threadKey = c136456aY.A01;
                if (threadKey != null) {
                    ((C145676r5) C273418w.A0D(c136456aY.A0X)).A00(fbUserSession2, C18O.A0g(threadKey));
                }
            }
        };
        this.A0e = C273318u.A01(context, 68312);
        this.A0V = AbstractC29061Hl.A00(context, fbUserSession, 67260);
        this.A0d = C273318u.A01(context, 67069);
        this.A0b = C273318u.A01(context, 67372);
        this.A0U = C273518x.A00(65727);
        this.A0Y = C273318u.A01(context, 82787);
        this.A0X = C273318u.A01(context, 100698);
        this.A0Z = C273518x.A00(16618);
        this.A0a = C273518x.A00(16658);
        this.A0c = C273318u.A01(context, 68612);
        this.A0W = C273318u.A01(context, 101325);
        this.A0T = C273318u.A01(context, 67952);
        this.A07 = ((C36571hz) ((C136526af) this.A0V.A00.get()).A02.A00.get()).A0D();
        this.A06 = AbstractC34111dN.A02;
        this.A03 = C60U.A0A;
        this.A08 = C5TE.A06;
        this.A0n = (C2B3) C273318u.A05(context, 67335);
        C2B8 c2b8 = C2B8.A0M;
        Context context2 = c41681s6.A0C;
        this.A0m = C2B3.A00(context2, fbUserSession, c2b8);
        this.A0F = true;
        this.A0C = AbstractC879047q.A00(context2);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A09 = immutableListM410of;
        C136566aj c136566aj = new C136566aj((C136546ah) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_TitleBarInterfaceSpec", "ThreadTitleBar", new Object[]{this.A0Q, this.A0R, this.A0f.A0C, this.A0g, new Object() { // from class: X.6ag
        }}));
        this.A0o = c136566aj;
        this.A0O = true;
        this.A0S = C273518x.A00(68133);
        this.A0L = C0RG.A00;
        c136476aa.A04 = c136496ac;
        C136556ai c136556ai = c136566aj.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c136556ai.A01;
        c1ye.A05("messaging.threadview.titlebar.TitleBarInterfaceSpec", "onTitleBarCreated");
        try {
            if (!C136556ai.A00(c136556ai)) {
                c1ye.A00();
                A03(this, false, false);
                this.A0v = true;
                this.A0s = new C136626ap(this);
                return;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.copresence.threadheader.copresencetitlebar.CopresenceTitleBarImplementation", "onTitleBarCreated");
            try {
                try {
                    throw AnonymousClass001.A0R("titleBarSurface");
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00df A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:7:0x003f, B:9:0x0043, B:43:0x00cb, B:45:0x00d3, B:40:0x00bf, B:61:0x013a, B:62:0x013d, B:46:0x00d9, B:48:0x00df, B:50:0x00f6, B:58:0x012f, B:49:0x00e8, B:56:0x012d, B:10:0x004f, B:12:0x0057, B:26:0x009c, B:28:0x00a0, B:30:0x00ae, B:29:0x00ac, B:13:0x005c, B:15:0x0062, B:17:0x0066, B:18:0x006b, B:24:0x0094, B:21:0x0071, B:23:0x0091, B:34:0x00b4, B:35:0x00b7, B:37:0x00b9, B:38:0x00bd), top: B:69:0x003f, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013e A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A01 == null || this.A0E) {
            return;
        }
        Context context = this.A0f.A0C;
        C182058hU c182058hU = new C182058hU((C182038hS) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_tooltip_TitleTooltipInterfaceSpec", "Tooltips", new Object[]{context, Boolean.valueOf(this.A0M), this.A03}));
        this.A0I = c182058hU;
        C182048hT c182048hT = c182058hU.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c182048hT.A04;
        c1ye.A05("messaging.threadview.titlebar.tooltip.TitleTooltipInterfaceSpec", "getTooltipString");
        try {
            if (c182048hT.A01 == null) {
                try {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.business.blurimages.blurimages.titlebartooltip.BlurImagesTitleBarTooltip");
                    try {
                        Boolean boolBZU = c182048hT.A03.BZU("com.facebook.messaging.business.blurimages.plugins.blurimages.BlurImagesKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC182068hV.A00;
                            if (i3 != i2 || (bool = AbstractC182068hV.A01) == null) {
                                if (AbstractC182068hV.A01 == null || i3 != i2) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A03("messaging.business.blurimages.blurimages.BlurImagesKillSwitch");
                                    try {
                                        try {
                                            AbstractC182068hV.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311319967763473L));
                                            AbstractC182068hV.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = AbstractC182068hV.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        if (zBooleanValue && c182048hT.A05) {
                            c182048hT.A00 = new BlurImagesTitleBarTooltip(c182048hT.A02);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c182048hT.A01 = obj;
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, -1763805368);
                        }
                        if (c182048hT.A01 != C1Y5.A03) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.business.blurimages.blurimages.titlebartooltip.BlurImagesTitleBarTooltip", "getTooltipString");
                        try {
                            try {
                                CharSequence text = c182048hT.A00.A00.getText(2132027595);
                                C24750yX.A0C(text);
                                C18P.A18(c1ye);
                                c1ye.A00();
                                if (text.length() != 0) {
                                    JWD jwd = (JWD) C273418w.A0D(this.A0W);
                                    C24750yX.A0C(context);
                                    I04 i04A01 = jwd.A01(context);
                                    i04A01.A0P(text);
                                    i04A01.A03 = 20000;
                                    i04A01.A0G(C0RG.A01);
                                    i04A01.A0L = new DIT(this);
                                    this.A0E = true;
                                    i04A01.A0C(this.A0g);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Exception e3) {
                        c182048hT.A01 = C1Y5.A03;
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
            } else if (c182048hT.A01 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C136456aY c136456aY, int i) {
        ThreadKey threadKey;
        String str;
        String str2 = i == 32 ? "tap_top_left_nav" : "tap_top_right_nav";
        C1SJ c1sj = (C1SJ) c136456aY.A0Z.A00.get();
        FbUserSession fbUserSession = c136456aY.A0Q;
        c1sj.A0C(fbUserSession, str2);
        ((C35221fa) c136456aY.A0a.A00.get()).A07("click_point", str2);
        C8BK c8bk = (C8BK) c136456aY.A0T.A00.get();
        ThreadKey threadKey2 = c136456aY.A01;
        if (i != 5) {
            str = i == 10 ? "thread_view_video" : "thread_view_audio";
            C2BJ c2bj = c136456aY.A0m;
            ThreadSummary threadSummary = c136456aY.A03.A03;
            c2bj.A09(threadSummary, threadSummary == null ? C2P5.A09(threadSummary) : false);
            Context context = c136456aY.A0g.getContext();
            C24750yX.A0C(context);
            ((C145146q2) AbstractC29061Hl.A04(context, fbUserSession, 67411)).A04(c136456aY.A01, c136456aY.A03.A03, c136456aY.A02, ImmutableList.m410of(), i);
            ThreadSummary threadSummary2 = c136456aY.A03.A03;
            if (c136456aY.A01 == null) {
                if (threadSummary2 == null || (threadKey = threadSummary2.A0g) == null || !ThreadKey.A0a(threadSummary2.A0i)) {
                    return;
                }
                C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A07(C41681s6.A00(c136456aY.A0f), 83048);
                String strA0g = C18O.A0g(threadKey);
                ThreadKey threadKey3 = c136456aY.A01;
                c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, null, threadKey3 != null ? C18O.A0g(threadKey3) : null, null, "thread_name_row", "thread_view", "render_thread_setting", "messenger", null, null));
                return;
            }
            return;
        }
        c8bk.A00(threadKey2, str);
        C2BJ c2bj2 = c136456aY.A0m;
        ThreadSummary threadSummary3 = c136456aY.A03.A03;
        c2bj2.A09(threadSummary3, threadSummary3 == null ? C2P5.A09(threadSummary3) : false);
        Context context2 = c136456aY.A0g.getContext();
        C24750yX.A0C(context2);
        ((C145146q2) AbstractC29061Hl.A04(context2, fbUserSession, 67411)).A04(c136456aY.A01, c136456aY.A03.A03, c136456aY.A02, ImmutableList.m410of(), i);
        ThreadSummary threadSummary22 = c136456aY.A03.A03;
        if (c136456aY.A01 == null) {
        }
    }

    public static void A02(C136456aY c136456aY, ImmutableList immutableList) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            AbstractC93944aY abstractC93944aY = (AbstractC93944aY) c4ggA0e.next();
            AnonymousClass001.A1H(sbA0k, abstractC93944aY.getClass());
            sbA0k.append(" (debugName=");
            sbA0k.append(abstractC93944aY.A04());
            sbA0k.append("); ");
        }
        C0NH c0nhA06 = C273418w.A06(c136456aY.A0U);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("The number of title bar action buttons exceeds the maximum 3. Actual: ");
        sbA0k2.append(immutableList.size());
        c0nhA06.DBR("LithoThreadViewTitleBarController", AnonymousClass001.A0Z(sbA0k, ". Buttons: ", sbA0k2));
        ImmutableList immutableListSubList = immutableList.subList(0, 3);
        if (!C24750yX.areEqual(c136456aY.A09, immutableListSubList)) {
            c136456aY.A09 = immutableListSubList;
            A03(c136456aY, false, false);
        }
        c136456aY.A00();
        UpButtonConfig upButtonConfig = c136456aY.A0p.A02;
        C24750yX.A0C(upButtonConfig);
        if (!C24750yX.areEqual(c136456aY.A06, upButtonConfig)) {
            c136456aY.A06 = upButtonConfig;
            A03(c136456aY, false, false);
        }
        A03(c136456aY, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C136456aY c136456aY, boolean z, boolean z2) {
        boolean z3;
        C136626ap c136626ap;
        boolean z4;
        long j;
        ThreadKey threadKey;
        Integer num = c136456aY.A0L;
        if (num == C0RG.A01) {
            c136456aY.A0L = C0RG.A0C;
            return;
        }
        if (num != C0RG.A0C) {
            C84583wT c84583wT = (C84583wT) c136456aY.A0b.A00.get();
            ThreadThemeInfo threadThemeInfo = c136456aY.A0K;
            MigColorScheme migColorScheme = c136456aY.A05.A0E;
            C24750yX.A0C(migColorScheme);
            final int iA04 = c84583wT.A04(migColorScheme, threadThemeInfo);
            C136596am c136596am = (C136596am) c136456aY.A0d.A00.get();
            ThreadThemeInfo threadThemeInfo2 = c136456aY.A0K;
            MigColorScheme migColorScheme2 = c136456aY.A05.A0E;
            C24750yX.A0C(migColorScheme2);
            c136596am.A00.A00.get();
            final int iA00 = C84583wT.A00(migColorScheme2, threadThemeInfo2);
            LithoView lithoView = c136456aY.A0g;
            lithoView.setBackgroundColor(iA00);
            final boolean z5 = AbstractC136606an.A01(EnumC28021Bz.A1r, c136456aY.A0B) == EnumC28021Bz.A2W;
            boolean z6 = true;
            if (z5 || ((threadKey = c136456aY.A01) != null && threadKey.A1I())) {
                z3 = true;
            } else {
                z3 = false;
                if (c136456aY.A0D) {
                }
            }
            c136456aY.A0S.A00.get();
            ThreadKey threadKey2 = c136456aY.A01;
            boolean zA01 = C51682Qq.A01(threadKey2 != null ? String.valueOf(threadKey2.A0w()) : null);
            C271918d c271918d = new C271918d(100073);
            final FbUserSession fbUserSession = c136456aY.A0Q;
            final C53062Yh c53062Yh = c136456aY.A0J;
            final InterfaceC78183kB interfaceC78183kB = c136456aY.A07;
            final InterfaceC36401HRb interfaceC36401HRb = c136456aY.A0j;
            final UpButtonConfig upButtonConfig = c136456aY.A06;
            final ThreadViewColorScheme threadViewColorScheme = c136456aY.A05;
            C60U c60u = c136456aY.A03;
            ThreadSummary threadSummary = c60u.A03;
            User user = c60u.A05;
            final boolean z7 = false;
            if (threadSummary != null) {
                ImmutableList immutableList = threadSummary.A1B;
                if (immutableList.size() <= 2 && user != null) {
                    C4GG it = immutableList.iterator();
                    C24750yX.A0C(it);
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ParticipantInfo participantInfo = ((ThreadParticipant) it.next()).A05;
                        if (C24750yX.areEqual(participantInfo.A0G, user.A0n)) {
                            Capabilities capabilities = participantInfo.A0I;
                            C24750yX.A0C(capabilities);
                            if (capabilities.A00(23)) {
                                z7 = true;
                            }
                        }
                    }
                }
            }
            final AbstractC90674Kz abstractC90674Kz = c136456aY.A0R;
            final MontageBucketInfo montageBucketInfo = c136456aY.A0H;
            String strA0P = (c136456aY.A0D || !c136456aY.A0O) ? "" : (zA01 && ((C83383tz) c271918d.get()).A01) ? c136456aY.A0f.A0P(2132026265) : c136456aY.A0A;
            final C1H4 c1h4 = c136456aY.A00;
            C181808h4 c181808h4 = c136456aY.A04;
            if (c181808h4 != null) {
                C181798h3 c181798h3 = c181808h4.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c181798h3.A08;
                c1ye.A05("messaging.threadview.titlebar.titleclick.TitleClickInterfaceSpec", "isClickable");
                try {
                    if (C181798h3.A00(c181798h3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04(AbstractC165597oP.A00(613), "isClickable");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        c136626ap = z6 ? c136456aY.A0s : null;
                    } else if (C181798h3.A01(c181798h3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadsettings.threadviewentrypoint.threadviewtitleclick.ThreadViewTitleClick", "isClickable");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        if (z6) {
                        }
                    } else {
                        c1ye.A00();
                        z6 = false;
                        if (z6) {
                        }
                    }
                } finally {
                    c1ye.A00();
                }
            }
            final ImmutableList immutableList2 = c136456aY.A09;
            final InterfaceC22000Adx interfaceC22000Adx = c136456aY.A0q;
            final C136506ad c136506ad = c136456aY.A0t;
            final boolean z8 = c136456aY.A0F;
            final Boolean boolValueOf = Boolean.valueOf(c136456aY.A0C);
            final Boolean boolValueOf2 = Boolean.valueOf(z);
            final Boolean boolValueOf3 = Boolean.valueOf(z2);
            final ThreadThemeInfo threadThemeInfo3 = c136456aY.A0K;
            User user2 = c136456aY.A03.A05;
            if (user2 != null) {
                z4 = user2.A0D();
            }
            final Boolean boolValueOf4 = Boolean.valueOf(z4);
            final Boolean boolValueOf5 = Boolean.valueOf(z3);
            final boolean z9 = c136456aY.A0D;
            final C136626ap c136626ap2 = c136626ap;
            final String str = strA0P;
            C1H4 c1h42 = new C1H4(fbUserSession, abstractC90674Kz, c1h4, montageBucketInfo, threadViewColorScheme, upButtonConfig, interfaceC22000Adx, c136626ap2, c136506ad, c53062Yh, interfaceC36401HRb, interfaceC78183kB, threadThemeInfo3, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, str, immutableList2, iA04, iA00, z7, z8, z5, z9) { // from class: X.6ao
                public final int A00;
                public final int A01;
                public final FbUserSession A02;
                public final AbstractC90674Kz A03;
                public final C1H4 A04;
                public final MontageBucketInfo A05;
                public final ThreadViewColorScheme A06;
                public final UpButtonConfig A07;
                public final InterfaceC22000Adx A08;
                public final C136626ap A09;
                public final C136506ad A0A;
                public final C53062Yh A0B;
                public final InterfaceC36401HRb A0C;
                public final InterfaceC78183kB A0D;
                public final ThreadThemeInfo A0E;
                public final Boolean A0F;
                public final Boolean A0G;
                public final Boolean A0H;
                public final Boolean A0I;
                public final Boolean A0J;
                public final String A0K;
                public final List A0L;
                public final boolean A0M;
                public final boolean A0N;
                public final boolean A0O;
                public final boolean A0P;
                public final boolean A0Q;

                {
                    C24750yX.A0G(interfaceC78183kB, 3);
                    C24750yX.A0G(interfaceC36401HRb, 4);
                    C24750yX.A0G(upButtonConfig, 5);
                    this.A02 = fbUserSession;
                    this.A0B = c53062Yh;
                    this.A0D = interfaceC78183kB;
                    this.A0C = interfaceC36401HRb;
                    this.A07 = upButtonConfig;
                    this.A06 = threadViewColorScheme;
                    this.A0O = z7;
                    this.A01 = iA04;
                    this.A03 = abstractC90674Kz;
                    this.A00 = iA00;
                    this.A05 = montageBucketInfo;
                    this.A0K = str;
                    this.A04 = c1h4;
                    this.A09 = c136626ap2;
                    this.A0L = immutableList2;
                    this.A08 = interfaceC22000Adx;
                    this.A0A = c136506ad;
                    this.A0P = z8;
                    this.A0F = boolValueOf;
                    this.A0G = boolValueOf2;
                    this.A0I = boolValueOf3;
                    this.A0E = threadThemeInfo3;
                    this.A0H = boolValueOf4;
                    this.A0M = z5;
                    this.A0J = boolValueOf5;
                    this.A0N = z9;
                    this.A0Q = true;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a) {
                    C51932Rw c51932RwA00;
                    C24750yX.A0G(c479229a, 0);
                    if (this.A0Q) {
                        c51932RwA00 = AbstractC51872Rq.A00(EnumC51922Rv.GLOBAL, "custom_title_transition_key");
                        c51932RwA00.A03(C2IU.A00);
                        c51932RwA00.A01(0.0f);
                        c51932RwA00.A02(0.0f);
                    } else {
                        c51932RwA00 = null;
                    }
                    C2S1.A00(c479229a, c51932RwA00);
                    int iAjM = this.A01;
                    if (iAjM == 0) {
                        iAjM = this.A06.A0E.AjM();
                    }
                    UpButtonConfig upButtonConfig2 = this.A07;
                    MigUpButtonConfig migUpButtonConfig = upButtonConfig2.A01;
                    CustomUpButtonConfig customUpButtonConfig = upButtonConfig2.A00;
                    FbUserSession fbUserSession2 = this.A02;
                    C41681s6 c41681s6 = c479229a.A06;
                    C53062Yh c53062Yh2 = this.A0B;
                    InterfaceC78183kB interfaceC78183kB2 = this.A0D;
                    AbstractC90674Kz abstractC90674Kz2 = this.A03;
                    boolean z10 = this.A0P;
                    ThreadViewColorScheme threadViewColorScheme2 = this.A06;
                    Boolean bool = this.A0F;
                    String str2 = this.A0K;
                    C1H4 c1h43 = this.A04;
                    MontageBucketInfo montageBucketInfo2 = this.A05;
                    C136626ap c136626ap3 = this.A09;
                    InterfaceC22000Adx interfaceC22000Adx2 = this.A08;
                    C136506ad c136506ad2 = this.A0A;
                    Boolean bool2 = this.A0G;
                    Boolean bool3 = this.A0H;
                    ThreadThemeInfo threadThemeInfo4 = this.A0E;
                    boolean z11 = this.A0M;
                    Boolean bool4 = this.A0J;
                    boolean z12 = this.A0O;
                    C1GB c1gbA0T = null;
                    if (z10) {
                        if (z11) {
                            str2 = null;
                            c136626ap3 = null;
                        }
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                        boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                        C29Y c29y = C29X.A02;
                        c1gbA0T = new C137966dE(fbUserSession2, abstractC90674Kz2, c1h43, new C29X(null, new C123305rI(c41681s6, EnumC51922Rv.GLOBAL, "custom_title_transition_key")), montageBucketInfo2, threadViewColorScheme2, interfaceC22000Adx2, c136626ap3, c136506ad2, c53062Yh2, interfaceC78183kB2, threadThemeInfo4, str2, z12, zBooleanValue2, zBooleanValue, zBooleanValue3, z11, zBooleanValue4);
                    }
                    C93994ad c93994adA05 = C93974ab.A05(c41681s6);
                    c93994adA05.A2P(fbUserSession2);
                    if (customUpButtonConfig != null) {
                        C2H4 c2h4A00 = C1GB.A00(c41681s6);
                        C41681s6 c41681s62 = c2h4A00.A00;
                        InterfaceC36401HRb interfaceC36401HRb2 = this.A0C;
                        MigColorScheme migColorScheme3 = threadViewColorScheme2.A0E;
                        C24750yX.A0C(migColorScheme3);
                        String strA0t = C18N.A0t(c41681s62.A0C, customUpButtonConfig.A00);
                        C94034ah c94034ahA05 = C94024ag.A05(c41681s62);
                        c94034ahA05.A2T(migColorScheme3);
                        c94034ahA05.A2P(48.0f);
                        c94034ahA05.A2R(iAjM);
                        c94034ahA05.A2Q(customUpButtonConfig.A01);
                        c94034ahA05.A2L(strA0t);
                        c94034ahA05.A0L();
                        c94034ahA05.A2S(new DS0(interfaceC36401HRb2, 4));
                        c94034ahA05.A0t(EnumC45451zD.A07.A00());
                        c94034ahA05.A01.A0A = true;
                        c2h4A00.A00(c94034ahA05.A2N());
                        c2h4A00.A00(c1gbA0T);
                        c1gbA0T = C2H5.A0T(c41681s6, c2h4A00);
                    }
                    c93994adA05.A2Q(c1gbA0T);
                    C93974ab c93974ab = c93994adA05.A01;
                    c93974ab.A02 = iAjM;
                    c93994adA05.A2S(migUpButtonConfig != null ? migUpButtonConfig.A00 : EnumC34121dP.A06);
                    c93994adA05.A2T(this.A0C);
                    Boolean bool5 = this.A0I;
                    c93974ab.A0E = bool5 != null ? bool5.booleanValue() : false;
                    c93994adA05.A2V(z11 ? C17700kr.A00 : this.A0L);
                    c93994adA05.A2R(threadViewColorScheme2.A0E);
                    c93974ab.A0C = true;
                    c93974ab.A00 = this.A00;
                    c93974ab.A0F = this.A0N;
                    c93974ab.A0H = true;
                    return c93994adA05.A2N();
                }
            };
            if (!c136456aY.A0N && C24750yX.areEqual(c136456aY.A0B, EnumC28021Bz.A1p.toString())) {
                lithoView.setImportantForAccessibility(4);
            }
            lithoView.A11(c1h42);
        }
    }

    @Override // p000X.C60G
    public void A3U() {
        this.A0L = C0RG.A01;
    }

    @Override // p000X.C60G
    public void A3V() {
        boolean z = this.A0L == C0RG.A0C;
        this.A0L = C0RG.A00;
        if (z) {
            A03(this, false, false);
        }
    }

    @Override // p000X.C60G
    public void CZe() {
        if (this.A0C) {
            A03(this, false, true);
        }
        this.A0i.A00();
        C136566aj c136566aj = this.A0o;
        if (c136566aj != null) {
            C136556ai c136556ai = c136566aj.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c136556ai.A01;
            c1ye.A05("messaging.threadview.titlebar.TitleBarInterfaceSpec", "onThreadExit");
            try {
                if (C136556ai.A00(c136556ai)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.copresence.threadheader.copresencetitlebar.CopresenceTitleBarImplementation", "onThreadExit");
                    try {
                        try {
                            throw AnonymousClass001.A0R("titleBarSurface");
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

    @Override // p000X.C60G
    public void CZg() {
        this.A0g.A16(false);
    }

    @Override // p000X.C60G
    public void CZn() {
        this.A0i.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[Catch: Exception -> 0x0083, all -> 0x0089, TRY_LEAVE, TryCatch #4 {Exception -> 0x0083, blocks: (B:8:0x002b, B:10:0x0033, B:18:0x004d, B:20:0x0059, B:22:0x0077, B:23:0x007e, B:11:0x0038, B:13:0x003e, B:15:0x0042, B:16:0x0047), top: B:52:0x002b, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #1 {all -> 0x00c7, blocks: (B:5:0x0017, B:7:0x001c, B:21:0x0074, B:31:0x0096, B:28:0x008a, B:43:0x00c3, B:44:0x00c6, B:32:0x0099, B:34:0x009f, B:36:0x00b1, B:40:0x00b8, B:35:0x00a8, B:38:0x00b6, B:8:0x002b, B:10:0x0033, B:18:0x004d, B:20:0x0059, B:22:0x0077, B:23:0x007e, B:11:0x0038, B:13:0x003e, B:15:0x0042, B:16:0x0047, B:25:0x0084, B:26:0x0088), top: B:51:0x0017, inners: #0, #2 }] */
    @Override // p000X.C60G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZs() {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        C181828h7 c181828h7 = this.A0G;
        if (c181828h7 != null) {
            C181818h6 c181818h6 = c181828h7.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c181818h6.A06;
            c1ye.A05("messaging.communitymessaging.threadviewscrolllistener.ThreadViewScrollListenerInterfaceSpec", "handleThreadScroll");
            try {
                if (c181818h6.A01 != null) {
                    if (c181818h6.A01 != C1Y5.A03) {
                    }
                    return;
                }
                atomicIntegerA15.getAndIncrement();
                String strA00 = AbstractC165597oP.A00(474);
                c1ye.A02("messaging.communitymessaging.threadview.communitychatthreadviewscrolllistener.CommunityChatThreadViewScrollListenerImplementation");
                try {
                    try {
                        Boolean boolBZU = c181818h6.A03.BZU(strA00);
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA00 = (AbstractC141336jP.A00 != i2 || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                        }
                        if (zA00) {
                            ThreadKey threadKey = c181818h6.A05;
                            C24750yX.A0G(threadKey, 0);
                            if (threadKey.A17()) {
                                Context context = c181818h6.A02;
                                AbstractC90674Kz abstractC90674Kz = c181818h6.A04;
                                C24750yX.A0H(context, 1, abstractC90674Kz);
                                CommunityChatThreadViewScrollListenerImplementation communityChatThreadViewScrollListenerImplementation = new CommunityChatThreadViewScrollListenerImplementation();
                                communityChatThreadViewScrollListenerImplementation.A00 = context;
                                communityChatThreadViewScrollListenerImplementation.A01 = abstractC90674Kz;
                                communityChatThreadViewScrollListenerImplementation.A02 = (C9wG) abstractC90674Kz.A00(67741);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c181818h6.A00 = communityChatThreadViewScrollListenerImplementation;
                                c181818h6.A01 = C1Y5.A02;
                            } else {
                                c181818h6.A01 = C1Y5.A03;
                            }
                            C18P.A17(c1ye);
                            if (c181818h6.A01 != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.threadview.communitychatthreadviewscrolllistener.CommunityChatThreadViewScrollListenerImplementation", "handleThreadScroll");
                                try {
                                    try {
                                        c181818h6.A00.A02.A00(EnumC177648We.A03);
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
                            return;
                        }
                    } catch (Exception e2) {
                        c181818h6.A01 = C1Y5.A03;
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
            } finally {
                c1ye.A00();
            }
        }
    }

    @Override // p000X.C60G
    public void Ca6() {
        this.A0g.A16(true);
    }

    @Override // p000X.C60G
    public void Crr() {
        this.A0N = true;
        this.A0g.setImportantForAccessibility(0);
    }

    @Override // p000X.C60G
    public void CxR(ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(threadViewColorScheme, 0);
        if (C24750yX.areEqual(this.A05, threadViewColorScheme) && C24750yX.areEqual(this.A0K, threadThemeInfo)) {
            return;
        }
        this.A05 = threadViewColorScheme;
        this.A0K = threadThemeInfo;
        A03(this, false, false);
    }

    @Override // p000X.C60G
    public void D1S(MontageBucketInfo montageBucketInfo) {
        if (C24750yX.areEqual(this.A0H, montageBucketInfo)) {
            return;
        }
        this.A0H = montageBucketInfo;
        A03(this, false, false);
    }

    @Override // p000X.C60G
    public void D51(boolean z) {
        boolean z2 = z != this.A0O;
        this.A0O = z;
        if (z2) {
            A03(this, false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0918 A[Catch: Exception -> 0x0aa7, all -> 0x0aa9, TryCatch #5 {Exception -> 0x0aa7, blocks: (B:109:0x040f, B:112:0x0431, B:114:0x0437, B:116:0x043d, B:118:0x044e, B:119:0x0464, B:139:0x0511, B:120:0x04b3, B:122:0x04c7, B:124:0x04d3, B:127:0x04d9, B:129:0x04e5, B:138:0x04f7, B:146:0x0531, B:176:0x0665, B:178:0x066d, B:179:0x0680, B:181:0x0698, B:183:0x06a6, B:187:0x06b1, B:192:0x06dc, B:194:0x06e4, B:195:0x06f7, B:197:0x071b, B:199:0x0721, B:203:0x0736, B:205:0x0741, B:207:0x0747, B:209:0x0758, B:211:0x0770, B:213:0x07a9, B:212:0x0788, B:218:0x07be, B:223:0x07d9, B:225:0x07eb, B:228:0x07f1, B:230:0x07f9, B:231:0x07fb, B:233:0x0813, B:234:0x082c, B:235:0x087a, B:227:0x07ef, B:240:0x0890, B:242:0x089a, B:244:0x08b2, B:245:0x08cf, B:247:0x08d8, B:246:0x08d4, B:254:0x08f6, B:256:0x08fe, B:258:0x0908, B:264:0x0915, B:266:0x091a, B:265:0x0918, B:273:0x097d, B:275:0x09b7, B:276:0x09b9, B:277:0x09d7, B:282:0x09ec, B:284:0x0a26, B:286:0x0a2a, B:288:0x0a34, B:289:0x0a3e, B:296:0x0a63, B:298:0x0a94, B:299:0x0a9b), top: B:346:0x040f, outer: #4 }] */
    @Override // p000X.C60G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D5Q(ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, Capabilities capabilities, String str, boolean z) {
        C5TN c5tnA03;
        C5TN c5tnA032;
        ImmutableList immutableListM410of;
        long j;
        Long l;
        EnumC198309Yl enumC198309Yl;
        C114015Wm c114015WmA00;
        String str2;
        C114015Wm c114015WmA002;
        EnumC168497uK enumC168497uK;
        boolean z2;
        boolean z3;
        C114015Wm c114015WmA003;
        C179818cm c179818cm;
        boolean zA0D;
        boolean zA0F;
        ParticipantInfo participantInfo;
        C24750yX.A0G(capabilities, 2);
        if (C24750yX.areEqual(this.A03, c60u) && C24750yX.areEqual(this.A01, threadKey) && C24750yX.areEqual(this.A08, capabilities) && C24750yX.areEqual(this.A02, navigationTrigger)) {
            return;
        }
        this.A03 = c60u;
        this.A01 = threadKey;
        this.A08 = capabilities;
        this.A02 = navigationTrigger;
        this.A0B = str;
        this.A0D = z;
        C136566aj c136566aj = this.A0o;
        if (c136566aj != null) {
            C136556ai c136556ai = c136566aj.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c136556ai.A01;
            c1ye.A05("messaging.threadview.titlebar.TitleBarInterfaceSpec", "onDataChanged");
            try {
                if (C136556ai.A00(c136556ai)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.copresence.threadheader.copresencetitlebar.CopresenceTitleBarImplementation", "onDataChanged");
                    try {
                        try {
                            throw AnonymousClass001.A0R("titleBarSurface");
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
        C136476aa c136476aa = this.A0i;
        AbstractC90674Kz abstractC90674Kz = this.A0R;
        ThreadSummary threadSummary = c60u.A03;
        User user = c60u.A05;
        FbUserSession fbUserSession = c136476aa.A09;
        Context context = c136476aa.A08;
        C5TM c5tm = (C5TM) AbstractC29061Hl.A04(context, fbUserSession, 65584);
        if (threadSummary != null) {
            c5tnA03 = C5TM.A02(c5tm.A01.A07(threadSummary), threadSummary, c5tm);
            if (c5tnA03 == null) {
                c5tnA03 = c5tm.A04(threadSummary);
            }
        } else {
            c5tnA03 = null;
            if (user != null) {
                c5tnA03 = C5TM.A03(user);
            }
        }
        c136476aa.A01 = threadSummary;
        ((C136096Zp) c136476aa.A0A.A00.get()).A06(fbUserSession, c5tnA03);
        C33901cz c33901cz = c60u.A06;
        UserKey userKey = (c5tnA03 == null || (participantInfo = c5tnA03.A01) == null) ? null : participantInfo.A0G;
        c136476aa.A06 = userKey;
        UserKey userKey2 = userKey;
        c136476aa.A02 = new C179738cc((C179718ca) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_subtitle_TitleBarSubtitleSpec", "All", new Object[]{context, userKey2, user, capabilities, threadSummary, c33901cz, abstractC90674Kz, fbUserSession}));
        c136476aa.A03 = new C179768cf((C179748cd) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_subtitlecomponent_TitleBarSubtitleComponentSpec", "All", new Object[]{context, userKey2, user, capabilities, threadSummary, c33901cz, fbUserSession, abstractC90674Kz}));
        c136476aa.A02();
        C0M4 c0m4 = this.A0V.A00;
        this.A07 = ((C136526af) c0m4.get()).A00(threadSummary, user);
        C136526af c136526af = (C136526af) c0m4.get();
        Context context2 = this.A0f.A0C;
        C24750yX.A0C(context2);
        if (z) {
            String string = context2.getString(2132034232);
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of2);
            c5tnA032 = new C5TN(null, immutableListM410of2, string, -1L);
        } else {
            C0M4 c0m42 = c136526af.A01.A00;
            if (threadSummary != null) {
                C5TM c5tm2 = (C5TM) c0m42.get();
                c5tnA032 = C5TM.A02(c5tm2.A01.A07(threadSummary), threadSummary, c5tm2);
                if (c5tnA032 == null) {
                    c5tnA032 = c5tm2.A04(threadSummary);
                }
            } else {
                c0m42.get();
                c5tnA032 = null;
                if (user != null) {
                    c5tnA032 = C5TM.A03(user);
                }
            }
        }
        this.A0J = c5tnA032;
        this.A04 = threadKey == null ? null : new C181808h4((C8h2) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_titleclick_TitleClickInterfaceSpec", "All", new Object[]{this.A0Q, context2, threadKey, c60u, capabilities, this.A0k, this.A0h, abstractC90674Kz, this.A0P}));
        this.A0G = threadKey != null ? new C181828h7((C8h5) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_threadviewscrolllistener_ThreadViewScrollListenerInterfaceSpec", "All", new Object[]{this.A0Q, context2, threadKey, abstractC90674Kz})) : null;
        final ThreadKey threadKey2 = this.A01;
        if (ThreadKey.A0t(threadKey2) || threadKey2 == null || this.A0D) {
            immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
        } else {
            C181838h8 c181838h8 = (C181838h8) this.A0e.A00.get();
            final FbUserSession fbUserSession2 = this.A0Q;
            C60U c60u2 = this.A03;
            C0X0 c0x0 = this.A0P;
            NavigationTrigger navigationTrigger2 = this.A02;
            Capabilities capabilities2 = this.A08;
            ThreadViewColorScheme threadViewColorScheme = this.A05;
            C134296Sd c134296Sd = this.A0k;
            InterfaceC141096ir interfaceC141096ir = this.A0h;
            String str3 = this.A0B;
            final EA0 ea0 = this.A0l;
            InterfaceC36401HRb interfaceC36401HRb = this.A0j;
            C24750yX.A0G(c60u2, 3);
            C24750yX.A0G(capabilities2, 6);
            C24750yX.A0G(ea0, 11);
            C24750yX.A0G(interfaceC36401HRb, 12);
            ImmutableList.Builder builder = ImmutableList.builder();
            C181858hA c181858hA = ((C181848h9) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_buttons_TitleBarButtonsSpec", "All", new Object[]{context2, fbUserSession2, threadKey2, c60u2, c0x0, capabilities2, navigationTrigger2, threadViewColorScheme, c134296Sd, interfaceC141096ir, str3, interfaceC36401HRb})).A00;
            AtomicInteger atomicInteger2 = C1Y5.A04;
            atomicInteger2.getAndIncrement();
            C1YE c1ye2 = c181858hA.A0a;
            c1ye2.A05("messaging.threadview.titlebar.buttons.TitleBarButtonsSpec", "getButtons");
            try {
                ArrayList arrayList = new ArrayList(C181858hA.A00(c181858hA));
                if (C181858hA.A0K(c181858hA)) {
                    atomicInteger2.getAndIncrement();
                    c1ye2.A04("messaging.publicchats.threadview.threadviewbutton.reportbeforejoiningbutton.ReportBeforeJoiningButtonImplementation", "getButtons");
                    try {
                        try {
                            ReportBeforeJoiningButtonImplementation reportBeforeJoiningButtonImplementation = c181858hA.A09;
                            Context context3 = reportBeforeJoiningButtonImplementation.A00;
                            FbUserSession fbUserSession3 = reportBeforeJoiningButtonImplementation.A02;
                            C0X0 c0x02 = reportBeforeJoiningButtonImplementation.A01;
                            MigColorScheme migColorScheme = reportBeforeJoiningButtonImplementation.A05.A0E;
                            C24750yX.A0C(migColorScheme);
                            arrayList.add(GFI.A00(context3, c0x02, fbUserSession3, reportBeforeJoiningButtonImplementation.A03, reportBeforeJoiningButtonImplementation.A04.A03, migColorScheme));
                            C18P.A18(c1ye2);
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                if (C181858hA.A0I(c181858hA)) {
                    atomicInteger2.getAndIncrement();
                    c1ye2.A04("messaging.payments.core.qrscannerbutton.ThreadViewTitleBarQRScannerButtonImplementation", "getButtons");
                    ThreadViewTitleBarQRScannerButtonImplementation threadViewTitleBarQRScannerButtonImplementation = c181858hA.A07;
                    int i = AbstractC93944aY.A00;
                    C141436jZ c141436jZ = new C141436jZ(threadViewTitleBarQRScannerButtonImplementation.A00.getResources().getString(2132031267));
                    MigColorScheme migColorScheme2 = threadViewTitleBarQRScannerButtonImplementation.A05.A0E;
                    C24750yX.A0C(migColorScheme2);
                    c141436jZ.A06 = migColorScheme2;
                    c141436jZ.A00 = ((C45761zk) C273418w.A0D(threadViewTitleBarQRScannerButtonImplementation.A02)).A04(EnumC34131dQ.A6X);
                    c141436jZ.A08 = "thread_view_title_bar_qr_scanner_button";
                    c141436jZ.A04 = new C94H(threadViewTitleBarQRScannerButtonImplementation, 4);
                    arrayList.add(new C114015Wm(c141436jZ));
                    C18P.A18(c1ye2);
                }
                if (C181858hA.A0J(c181858hA)) {
                    atomicInteger2.getAndIncrement();
                    c1ye2.A04("messaging.publicchats.threadview.threadviewbutton.NotificationButtonImplementation", "getButtons");
                    NotificationButtonImplementation notificationButtonImplementation = c181858hA.A08;
                    ThreadSummary threadSummary2 = notificationButtonImplementation.A04.A03;
                    Object obj = notificationButtonImplementation.A02.A00.get();
                    if (threadSummary2 != null) {
                        zA0D = ((C40321pS) obj).A0D(threadSummary2);
                    } else {
                        zA0D = false;
                        if (!((C40321pS) obj).A02(notificationButtonImplementation.A03).A02()) {
                            zA0D = true;
                        }
                    }
                    FbUserSession fbUserSession4 = notificationButtonImplementation.A01;
                    Context context4 = notificationButtonImplementation.A00;
                    MigColorScheme migColorScheme3 = notificationButtonImplementation.A05.A0E;
                    C24750yX.A0C(migColorScheme3);
                    arrayList.add(C7BU.A00(context4, fbUserSession4, notificationButtonImplementation.A03, migColorScheme3, new AnonymousClass923(notificationButtonImplementation, 1), zA0D));
                    long j2 = c1ye2.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C181858hA.A0L(c181858hA)) {
                    atomicInteger2.getAndIncrement();
                    c1ye2.A04("messaging.publicchats.threadview.threadviewbutton.sharebutton.BroadcastChannelShareButtonImplementation", "getButtons");
                    BroadcastChannelShareButtonImplementation broadcastChannelShareButtonImplementation = c181858hA.A0A;
                    FbUserSession fbUserSession5 = broadcastChannelShareButtonImplementation.A01;
                    Context context5 = broadcastChannelShareButtonImplementation.A00;
                    MigColorScheme migColorScheme4 = broadcastChannelShareButtonImplementation.A04.A0E;
                    C24750yX.A0C(migColorScheme4);
                    arrayList.add(AbstractC27701D0l.A00(context5, fbUserSession5, broadcastChannelShareButtonImplementation.A02, broadcastChannelShareButtonImplementation.A03.A03, migColorScheme4));
                    C18P.A18(c1ye2);
                }
                if (C181858hA.A0H(c181858hA)) {
                    atomicInteger2.getAndIncrement();
                    c1ye2.A04("messaging.nativepagereply.biimthreadactionsystem.entrypoint.TASEntrypointButton", "getButtons");
                    TASEntrypointButton tASEntrypointButton = c181858hA.A06;
                    ThreadKey threadKey3 = tASEntrypointButton.A06;
                    C182928jD.A00(EnumC182938jE.IMPRESSION, EnumC182948jF.ENTRYPOINT, (C182928jD) tASEntrypointButton.A04.A00.get(), String.valueOf(threadKey3.A05), String.valueOf(threadKey3.A02));
                    int i2 = AbstractC93944aY.A00;
                    C141436jZ c141436jZ2 = new C141436jZ(tASEntrypointButton.A00.getResources().getString(2132033900));
                    MigColorScheme migColorScheme5 = tASEntrypointButton.A07.A0E;
                    C24750yX.A0C(migColorScheme5);
                    c141436jZ2.A06 = migColorScheme5;
                    c141436jZ2.A00 = ((C45761zk) tASEntrypointButton.A05.A00.get()).A05(EnumC34131dQ.A7O, EnumC45771zl.SIZE_32);
                    c141436jZ2.A08 = "thread_action_system_button";
                    c141436jZ2.A04 = tASEntrypointButton.A08;
                    arrayList.add(new C114015Wm(c141436jZ2));
                    long j3 = c1ye2.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                try {
                    if (C181858hA.A0Q(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.rtc.threadviewbutton.voip.implementation.VoipButtonImplementation", "getButtons");
                        try {
                            final VoipButtonImplementation voipButtonImplementation = c181858hA.A0F;
                            final ThreadKey threadKey4 = c181858hA.A0Z;
                            ThreadViewColorScheme threadViewColorScheme2 = c181858hA.A0c;
                            C24750yX.A0G(threadKey4, 0);
                            C24750yX.A0G(threadViewColorScheme2, 1);
                            boolean zA0m = ThreadKey.A0m(threadKey4);
                            C0M4 c0m43 = voipButtonImplementation.A09.A00;
                            c0m43.get();
                            FbUserSession fbUserSession6 = voipButtonImplementation.A02;
                            boolean zA00 = C80183nt.A00(fbUserSession6, threadKey4);
                            if (!zA0m || zA00) {
                                C142916mG c142916mG = (C142916mG) AbstractC272018e.A05(66966);
                                c0m43.get();
                                C33901cz c33901cz2 = voipButtonImplementation.A0G.A06;
                                boolean z4 = false;
                                if (c33901cz2 != null && (c179818cm = (C179818cm) c33901cz2.A02(null, C179818cm.class)) != null && c179818cm.A02) {
                                    z4 = true;
                                }
                                C179818cm c179818cm2 = (C179818cm) c33901cz2.A02(null, C179818cm.class);
                                if (c179818cm2 != null) {
                                    enumC168497uK = c179818cm2.A00;
                                    z2 = true;
                                    if (!c179818cm2.A03) {
                                    }
                                    if (z4) {
                                        z3 = true;
                                        if (!z2) {
                                        }
                                        EA0 ea02 = new EA0() { // from class: X.8Vs
                                            /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
                                            @Override // p000X.EA0
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public void BsJ(View view, String str4, int i3) {
                                                C24750yX.A0G(view, 1);
                                                VoipButtonImplementation voipButtonImplementation2 = voipButtonImplementation;
                                                C5TV c5tv = voipButtonImplementation2.A0D;
                                                if (c5tv.A0P() && ((C41321rL) C273418w.A0D(voipButtonImplementation2.A0B)).A0G(voipButtonImplementation2.A02)) {
                                                    c5tv.A04();
                                                }
                                                A2P a2p = (A2P) C273418w.A0D(voipButtonImplementation2.A08);
                                                ThreadKey threadKey5 = threadKey4;
                                                FbUserSession fbUserSession7 = voipButtonImplementation2.A02;
                                                a2p.A01(fbUserSession7, threadKey5);
                                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                C125315v5 c125315v5 = (C125315v5) AbstractC272018e.A05(67836);
                                                ThreadKey threadKey6 = voipButtonImplementation2.A0E;
                                                if (c125315v5.A02(fbUserSession7, threadKey6)) {
                                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                                    if (mobileConfigUnsafeContext.Ac4(36313570534825342L) && mobileConfigUnsafeContext.Ac4(36313570534432123L)) {
                                                        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                                                        String strA0q = AbstractC165617oR.A0q(threadKey6.A05);
                                                        if (strA0q == null) {
                                                            throw AnonymousClass001.A0P("viewerUserId should not be null");
                                                        }
                                                        String strA0q2 = AbstractC165617oR.A0q(threadKey6.A02);
                                                        if (strA0q2 == null) {
                                                            throw AnonymousClass001.A0P("otherUserId should not be null");
                                                        }
                                                        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctx.confirm_calling");
                                                        n3iA0D.A02("page_id", strA0q2);
                                                        n3iA0D.A02("user_id", strA0q);
                                                        n3iA0D.A01(new C36871Heg(new HKA(voipButtonImplementation2, fbUserSession7, strA0q2, strA0q, 1)), "on_confirm_callback");
                                                        c44827L7jA06.A0A(voipButtonImplementation2.A00, voipButtonImplementation2.A01, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 30, 30);
                                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_button_impression");
                                                        if (c62112rgA0A.isSampled()) {
                                                            try {
                                                                AbstractC76803hP.A0T(c62112rgA0A, strA0q2, "page_id");
                                                                AbstractC76803hP.A0T(c62112rgA0A, strA0q, "user_id");
                                                                c62112rgA0A.Beo();
                                                            } catch (NumberFormatException e3) {
                                                                C18960nH.A0N("VoipButtonImplementation", "logCallConfirmImpressionEvent failed with exception! pageId:%s userId:%s Exception:%s", strA0q2, strA0q, e3.getMessage());
                                                            }
                                                        }
                                                    } else {
                                                        VoipButtonImplementation.A00(fbUserSession7, voipButtonImplementation2);
                                                    }
                                                }
                                                ea0.BsJ(view, str4, i3);
                                            }

                                            @Override // p000X.EA0
                                            public void CDQ(int i3) {
                                            }
                                        };
                                        MigColorScheme migColorScheme6 = threadViewColorScheme2.A0E;
                                        C24750yX.A0C(migColorScheme6);
                                        c114015WmA003 = c142916mG.A00(enumC168497uK, fbUserSession6, threadKey4, migColorScheme6, ea02, z3);
                                    }
                                    z3 = false;
                                    EA0 ea022 = new EA0() { // from class: X.8Vs
                                        /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
                                        @Override // p000X.EA0
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public void BsJ(View view, String str4, int i3) {
                                            C24750yX.A0G(view, 1);
                                            VoipButtonImplementation voipButtonImplementation2 = voipButtonImplementation;
                                            C5TV c5tv = voipButtonImplementation2.A0D;
                                            if (c5tv.A0P() && ((C41321rL) C273418w.A0D(voipButtonImplementation2.A0B)).A0G(voipButtonImplementation2.A02)) {
                                                c5tv.A04();
                                            }
                                            A2P a2p = (A2P) C273418w.A0D(voipButtonImplementation2.A08);
                                            ThreadKey threadKey5 = threadKey4;
                                            FbUserSession fbUserSession7 = voipButtonImplementation2.A02;
                                            a2p.A01(fbUserSession7, threadKey5);
                                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                            C125315v5 c125315v5 = (C125315v5) AbstractC272018e.A05(67836);
                                            ThreadKey threadKey6 = voipButtonImplementation2.A0E;
                                            if (c125315v5.A02(fbUserSession7, threadKey6)) {
                                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                                if (mobileConfigUnsafeContext.Ac4(36313570534825342L) && mobileConfigUnsafeContext.Ac4(36313570534432123L)) {
                                                    C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                                                    String strA0q = AbstractC165617oR.A0q(threadKey6.A05);
                                                    if (strA0q == null) {
                                                        throw AnonymousClass001.A0P("viewerUserId should not be null");
                                                    }
                                                    String strA0q2 = AbstractC165617oR.A0q(threadKey6.A02);
                                                    if (strA0q2 == null) {
                                                        throw AnonymousClass001.A0P("otherUserId should not be null");
                                                    }
                                                    N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctx.confirm_calling");
                                                    n3iA0D.A02("page_id", strA0q2);
                                                    n3iA0D.A02("user_id", strA0q);
                                                    n3iA0D.A01(new C36871Heg(new HKA(voipButtonImplementation2, fbUserSession7, strA0q2, strA0q, 1)), "on_confirm_callback");
                                                    c44827L7jA06.A0A(voipButtonImplementation2.A00, voipButtonImplementation2.A01, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 30, 30);
                                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_button_impression");
                                                    if (c62112rgA0A.isSampled()) {
                                                        try {
                                                            AbstractC76803hP.A0T(c62112rgA0A, strA0q2, "page_id");
                                                            AbstractC76803hP.A0T(c62112rgA0A, strA0q, "user_id");
                                                            c62112rgA0A.Beo();
                                                        } catch (NumberFormatException e3) {
                                                            C18960nH.A0N("VoipButtonImplementation", "logCallConfirmImpressionEvent failed with exception! pageId:%s userId:%s Exception:%s", strA0q2, strA0q, e3.getMessage());
                                                        }
                                                    }
                                                } else {
                                                    VoipButtonImplementation.A00(fbUserSession7, voipButtonImplementation2);
                                                }
                                            }
                                            ea0.BsJ(view, str4, i3);
                                        }

                                        @Override // p000X.EA0
                                        public void CDQ(int i3) {
                                        }
                                    };
                                    MigColorScheme migColorScheme62 = threadViewColorScheme2.A0E;
                                    C24750yX.A0C(migColorScheme62);
                                    c114015WmA003 = c142916mG.A00(enumC168497uK, fbUserSession6, threadKey4, migColorScheme62, ea022, z3);
                                } else {
                                    enumC168497uK = null;
                                }
                                z2 = false;
                                if (z4) {
                                }
                                z3 = false;
                                EA0 ea0222 = new EA0() { // from class: X.8Vs
                                    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
                                    @Override // p000X.EA0
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public void BsJ(View view, String str4, int i3) {
                                        C24750yX.A0G(view, 1);
                                        VoipButtonImplementation voipButtonImplementation2 = voipButtonImplementation;
                                        C5TV c5tv = voipButtonImplementation2.A0D;
                                        if (c5tv.A0P() && ((C41321rL) C273418w.A0D(voipButtonImplementation2.A0B)).A0G(voipButtonImplementation2.A02)) {
                                            c5tv.A04();
                                        }
                                        A2P a2p = (A2P) C273418w.A0D(voipButtonImplementation2.A08);
                                        ThreadKey threadKey5 = threadKey4;
                                        FbUserSession fbUserSession7 = voipButtonImplementation2.A02;
                                        a2p.A01(fbUserSession7, threadKey5);
                                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                        C125315v5 c125315v5 = (C125315v5) AbstractC272018e.A05(67836);
                                        ThreadKey threadKey6 = voipButtonImplementation2.A0E;
                                        if (c125315v5.A02(fbUserSession7, threadKey6)) {
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                            if (mobileConfigUnsafeContext.Ac4(36313570534825342L) && mobileConfigUnsafeContext.Ac4(36313570534432123L)) {
                                                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                                                String strA0q = AbstractC165617oR.A0q(threadKey6.A05);
                                                if (strA0q == null) {
                                                    throw AnonymousClass001.A0P("viewerUserId should not be null");
                                                }
                                                String strA0q2 = AbstractC165617oR.A0q(threadKey6.A02);
                                                if (strA0q2 == null) {
                                                    throw AnonymousClass001.A0P("otherUserId should not be null");
                                                }
                                                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctx.confirm_calling");
                                                n3iA0D.A02("page_id", strA0q2);
                                                n3iA0D.A02("user_id", strA0q);
                                                n3iA0D.A01(new C36871Heg(new HKA(voipButtonImplementation2, fbUserSession7, strA0q2, strA0q, 1)), "on_confirm_callback");
                                                c44827L7jA06.A0A(voipButtonImplementation2.A00, voipButtonImplementation2.A01, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 30, 30);
                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_button_impression");
                                                if (c62112rgA0A.isSampled()) {
                                                    try {
                                                        AbstractC76803hP.A0T(c62112rgA0A, strA0q2, "page_id");
                                                        AbstractC76803hP.A0T(c62112rgA0A, strA0q, "user_id");
                                                        c62112rgA0A.Beo();
                                                    } catch (NumberFormatException e3) {
                                                        C18960nH.A0N("VoipButtonImplementation", "logCallConfirmImpressionEvent failed with exception! pageId:%s userId:%s Exception:%s", strA0q2, strA0q, e3.getMessage());
                                                    }
                                                }
                                            } else {
                                                VoipButtonImplementation.A00(fbUserSession7, voipButtonImplementation2);
                                            }
                                        }
                                        ea0.BsJ(view, str4, i3);
                                    }

                                    @Override // p000X.EA0
                                    public void CDQ(int i3) {
                                    }
                                };
                                MigColorScheme migColorScheme622 = threadViewColorScheme2.A0E;
                                C24750yX.A0C(migColorScheme622);
                                c114015WmA003 = c142916mG.A00(enumC168497uK, fbUserSession6, threadKey4, migColorScheme622, ea0222, z3);
                            } else {
                                ThreadSummary threadSummary3 = voipButtonImplementation.A0G.A03;
                                if (threadSummary3 != null && AbstractC118605iD.A01(threadSummary3)) {
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "rtc_marketplace_call_button_impression");
                                    if (c62112rgA0A.isSampled()) {
                                        c62112rgA0A.A7f("event", "call_button_impression");
                                        c62112rgA0A.A7f("thread_key", threadKey4.toString());
                                        c62112rgA0A.Beo();
                                    }
                                }
                                C7YG c7yg = (C7YG) AbstractC272018e.A05(82080);
                                C21467ANv c21467ANv = new C21467ANv(voipButtonImplementation, ea0, 2);
                                MigColorScheme migColorScheme7 = threadViewColorScheme2.A0E;
                                C24750yX.A0C(migColorScheme7);
                                int i3 = AbstractC93944aY.A00;
                                C141436jZ c141436jZ3 = new C141436jZ(AbstractC93744aC.A0k(c7yg.A00.getResources(), 2132035507));
                                c141436jZ3.A06 = migColorScheme7;
                                c141436jZ3.A04 = new C94H(c21467ANv, 6);
                                c141436jZ3.A00 = ((C45761zk) C273418w.A0D(c7yg.A01)).A04(EnumC34131dQ.A5X);
                                c141436jZ3.A08 = "audio_call_button";
                                c114015WmA003 = new C114015Wm(c141436jZ3);
                            }
                            arrayList.add(c114015WmA003);
                            long j4 = c1ye2.A00;
                            if (Systrace.A0F(j4)) {
                                C0CT.A00(j4, 820237276);
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    }
                    if (C181858hA.A0N(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.rtc.threadviewbutton.callrequest.implementation.BICCallRequestButton", "getButtons");
                        BICCallRequestButton bICCallRequestButton = c181858hA.A0C;
                        int i4 = AbstractC93944aY.A00;
                        C141436jZ c141436jZ4 = new C141436jZ(bICCallRequestButton.A00.getString(2132019120));
                        MigColorScheme migColorScheme8 = bICCallRequestButton.A05.A0E;
                        C24750yX.A0C(migColorScheme8);
                        c141436jZ4.A06 = migColorScheme8;
                        c141436jZ4.A00 = ((C45761zk) C273418w.A0D(bICCallRequestButton.A03)).A04(EnumC34131dQ.A5Y);
                        c141436jZ4.A04 = new C94H(bICCallRequestButton, 5);
                        c141436jZ4.A08 = "call_request_button";
                        arrayList.add(new C114015Wm(c141436jZ4));
                        C18P.A18(c1ye2);
                    }
                    if (C181858hA.A0P(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.rtc.threadviewbutton.videocalling.implementation.VideoCallingButtonImplementation", "getButtons");
                        try {
                            try {
                                VideoCallingButtonImplementation videoCallingButtonImplementation = c181858hA.A0E;
                                ThreadKey threadKey5 = c181858hA.A0Z;
                                C60U c60u3 = c181858hA.A0b;
                                ThreadViewColorScheme threadViewColorScheme3 = c181858hA.A0c;
                                C24750yX.A0G(threadKey5, 0);
                                C24750yX.A0G(c60u3, 1);
                                C24750yX.A0G(threadViewColorScheme3, 3);
                                ThreadSummary threadSummary4 = c60u3.A03;
                                if (threadSummary4 == null) {
                                    C2MQ c2mq = new C2MQ();
                                    c2mq.A0i = threadKey5;
                                    c2mq.A0c = EnumC28011By.A0S;
                                    threadSummary4 = new ThreadSummary(c2mq);
                                }
                                C21467ANv c21467ANv2 = new C21467ANv(videoCallingButtonImplementation, ea0, 1);
                                C0M4 c0m44 = videoCallingButtonImplementation.A07.A00;
                                c0m44.get();
                                FbUserSession fbUserSession7 = videoCallingButtonImplementation.A01;
                                if (C80183nt.A00(fbUserSession7, threadKey5) || !ThreadKey.A0m(threadKey5)) {
                                    C142906mF c142906mF = (C142906mF) videoCallingButtonImplementation.A0A.A00.get();
                                    c142906mF.A00 = c60u3.A06;
                                    MigColorScheme migColorScheme9 = threadViewColorScheme3.A0E;
                                    C24750yX.A0C(migColorScheme9);
                                    c114015WmA002 = c142906mF.A00(fbUserSession7, threadKey5, migColorScheme9, c21467ANv2);
                                } else {
                                    C80183nt c80183nt = (C80183nt) c0m44.get();
                                    C24750yX.A0G(threadSummary4, 1);
                                    if (C80183nt.A01(fbUserSession7, threadSummary4, c80183nt, true)) {
                                        C7YH c7yh = (C7YH) AbstractC272018e.A05(82079);
                                        MigColorScheme migColorScheme10 = threadViewColorScheme3.A0E;
                                        C24750yX.A0C(migColorScheme10);
                                        int i5 = AbstractC93944aY.A00;
                                        C141436jZ c141436jZ5 = new C141436jZ(AbstractC93744aC.A0k(c7yh.A00.getResources(), 2132035508));
                                        c141436jZ5.A06 = migColorScheme10;
                                        c141436jZ5.A04 = new C94H(c21467ANv2, 7);
                                        c141436jZ5.A00 = ((C45761zk) C273418w.A0D(c7yh.A01)).A04(EnumC34131dQ.A1U);
                                        c141436jZ5.A08 = "video_call_button";
                                        c114015WmA002 = new C114015Wm(c141436jZ5);
                                    } else {
                                        c114015WmA002 = null;
                                    }
                                }
                                arrayList.add(c114015WmA002);
                                long j5 = c1ye2.A00;
                                if (Systrace.A0F(j5)) {
                                    C0CT.A00(j5, 820237276);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } catch (Exception e4) {
                            throw e4;
                        }
                    }
                    if (C181858hA.A0O(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.rtc.threadviewbutton.joincall.implementation.JoinCallButtonImplementation", "getButtons");
                        JoinCallButtonImplementation joinCallButtonImplementation = c181858hA.A0D;
                        ThreadSummary threadSummary5 = joinCallButtonImplementation.A0A.A03;
                        if (threadSummary5 == null) {
                            ThreadKey threadKey6 = joinCallButtonImplementation.A08;
                            C2MQ c2mq2 = new C2MQ();
                            c2mq2.A02(threadKey6);
                            c2mq2.A0c = EnumC28011By.A0S;
                            threadSummary5 = new ThreadSummary(c2mq2);
                        }
                        C21467ANv c21467ANv3 = new C21467ANv(joinCallButtonImplementation, ea0, 0);
                        C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                        FbUserSession fbUserSession8 = joinCallButtonImplementation.A01;
                        boolean z5 = c34331dm.A03(fbUserSession8, 37) && ((str2 = threadSummary5.BJ5().A01) == C18M.A00(40) || str2 == C18M.A00(39));
                        C27538Cwu c27538Cwu = (C27538Cwu) AbstractC272018e.A05(82078);
                        c27538Cwu.A00 = z5;
                        MigColorScheme migColorScheme11 = joinCallButtonImplementation.A0B.A0E;
                        C24750yX.A0C(migColorScheme11);
                        arrayList.add(c27538Cwu.A00(fbUserSession8, migColorScheme11, c21467ANv3));
                        C18P.A18(c1ye2);
                    }
                    if (C181858hA.A0M(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.rtc.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation", "getButtons");
                        CallOptionsButtonImplementation callOptionsButtonImplementation = c181858hA.A0B;
                        C60U c60u4 = callOptionsButtonImplementation.A0D;
                        ThreadSummary threadSummary6 = c60u4.A03;
                        if (threadSummary6 == null) {
                            ThreadKey threadKey7 = callOptionsButtonImplementation.A0B;
                            C2MQ c2mq3 = new C2MQ();
                            c2mq3.A02(threadKey7);
                            c2mq3.A0c = EnumC28011By.A0S;
                            threadSummary6 = new ThreadSummary(c2mq3);
                        }
                        FbUserSession fbUserSession9 = callOptionsButtonImplementation.A01;
                        Context context6 = callOptionsButtonImplementation.A00;
                        ThreadKey threadKey8 = callOptionsButtonImplementation.A0B;
                        boolean z6 = AbstractC181898hE.A00(context6, fbUserSession9, threadKey8, threadSummary6, (C80183nt) C273418w.A0D(callOptionsButtonImplementation.A07), c60u4, callOptionsButtonImplementation.A0F) && (!ThreadKey.A0m(threadKey8) || C80183nt.A01(fbUserSession9, threadSummary6, (C80183nt) C273418w.A0D(callOptionsButtonImplementation.A07), C24750yX.A0Q(0, fbUserSession9, threadSummary6)));
                        C21466ANu c21466ANu = new C21466ANu(callOptionsButtonImplementation, ea0, z6);
                        ThreadSummary threadSummary7 = callOptionsButtonImplementation.A0D.A03;
                        if (threadSummary7 != null && AbstractC118605iD.A01(threadSummary7)) {
                            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "rtc_marketplace_call_button_impression");
                            if (c62112rgA0A2.isSampled()) {
                                c62112rgA0A2.A7f("event", "call_button_impression");
                                c62112rgA0A2.A7f("thread_key", threadKey8.toString());
                                c62112rgA0A2.Beo();
                            }
                        }
                        if (z6) {
                            C142906mF c142906mF2 = (C142906mF) C273418w.A0D(callOptionsButtonImplementation.A09);
                            c142906mF2.A00 = c60u4.A06;
                            MigColorScheme migColorScheme12 = callOptionsButtonImplementation.A0E.A0E;
                            C24750yX.A0C(migColorScheme12);
                            c114015WmA00 = c142906mF2.A00(fbUserSession9, threadKey8, migColorScheme12, c21466ANu);
                        } else {
                            C142916mG c142916mG2 = (C142916mG) C273418w.A0D(callOptionsButtonImplementation.A0A);
                            MigColorScheme migColorScheme13 = callOptionsButtonImplementation.A0E.A0E;
                            C24750yX.A0C(migColorScheme13);
                            c114015WmA00 = c142916mG2.A00(EnumC168497uK.CALL_REQUEST_BUTTON, fbUserSession9, threadKey8, migColorScheme13, c21466ANu, false);
                        }
                        arrayList.add(c114015WmA00);
                        C18P.A18(c1ye2);
                    }
                    if (C181858hA.A0C(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.threadviewbutton.BuyerViewCatalogButton", "getButtons");
                        arrayList.add(c181858hA.A01.A00());
                        C18P.A18(c1ye2);
                    }
                    if (C181858hA.A0B(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.appointments.consumerbooking.titlebarbutton.ThreadTitleBarPageAppointmentButton", "getButtons");
                        ThreadTitleBarPageAppointmentButton threadTitleBarPageAppointmentButton = c181858hA.A00;
                        C99A c99a = (C99A) threadTitleBarPageAppointmentButton.A03.A06.A02(null, C99A.class);
                        if (c99a == null || (enumC198309Yl = c99a.A00) == null) {
                            enumC198309Yl = EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        }
                        C9ZY c9zy = enumC198309Yl.equals(EnumC198309Yl.BOOK_NOW) ? C9ZY.LEAD_FORM_BOOK_NOW : C9ZY.APPOINTMENT_REQUEST;
                        Context context7 = threadTitleBarPageAppointmentButton.A00;
                        ThreadKey threadKey9 = threadTitleBarPageAppointmentButton.A02;
                        C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(74));
                        if (c62112rgA0A3.isSampled()) {
                            AbstractC93754aD.A19(c62112rgA0A3, threadKey9);
                            AbstractC93744aC.A1A(c62112rgA0A3, threadKey9.A02);
                            c62112rgA0A3.A5q(ThreadTitleBarPageAppointmentButton.A05, "entrypoint");
                            c62112rgA0A3.A5q(c9zy, "action_type");
                            c62112rgA0A3.Beo();
                        }
                        int i6 = AbstractC93944aY.A00;
                        C141436jZ c141436jZ6 = new C141436jZ(context7.getString(2132034157));
                        MigColorScheme migColorScheme14 = threadTitleBarPageAppointmentButton.A04.A0E;
                        C24750yX.A0C(migColorScheme14);
                        c141436jZ6.A06 = migColorScheme14;
                        c141436jZ6.A00 = AbstractC93754aD.A0O().A04(ThreadTitleBarPageAppointmentButton.A06);
                        FbUserSession fbUserSession10 = threadTitleBarPageAppointmentButton.A01;
                        C24750yX.A0G(fbUserSession10, 0);
                        C24750yX.A0G(threadKey9, 2);
                        c141436jZ6.A04 = new C21248AEd(3, context7, enumC198309Yl, fbUserSession10, threadKey9);
                        c141436jZ6.A08 = "request_appointment_button";
                        arrayList.add(new C114015Wm(c141436jZ6));
                        C18P.A18(c1ye2);
                    }
                    if (C181858hA.A0D(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.communitymessaging.channelinvite.threadviewtitlebarchannelinvitebutton.ThreadViewTitleBarChannelInviteButtonImplementation", "getButtons");
                        ThreadViewTitleBarChannelInviteButtonImplementation threadViewTitleBarChannelInviteButtonImplementation = c181858hA.A02;
                        ThreadSummary threadSummary8 = threadViewTitleBarChannelInviteButtonImplementation.A02.A03;
                        if (threadSummary8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C181968hL c181968hL = (C181968hL) AbstractC272018e.A05(68063);
                        FbUserSession fbUserSession11 = threadViewTitleBarChannelInviteButtonImplementation.A01;
                        Context context8 = threadViewTitleBarChannelInviteButtonImplementation.A00;
                        ThreadKey threadKey10 = threadSummary8.A0i;
                        C24750yX.A0C(threadKey10);
                        long j6 = threadSummary8.A06;
                        ThreadKey threadKey11 = threadSummary8.A0g;
                        if (threadKey11 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        MigColorScheme migColorScheme15 = threadViewTitleBarChannelInviteButtonImplementation.A03.A0E;
                        C24750yX.A0C(migColorScheme15);
                        arrayList.add(c181968hL.A00(context8, fbUserSession11, threadKey10, threadKey11, migColorScheme15, j6));
                        long j7 = c1ye2.A00;
                        if (Systrace.A0F(j7)) {
                            C0CT.A00(j7, 820237276);
                        }
                    }
                    if (C181858hA.A0E(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.communitymessaging.threadviewbutton.notificationcontrol.implementation.NotificationControlButton", "getButtons");
                        NotificationControlButton notificationControlButton = c181858hA.A03;
                        ThreadSummary threadSummary9 = notificationControlButton.A09.A03;
                        if (threadSummary9 != null) {
                            int iB2T = threadSummary9.B2T();
                            NotificationSetting notificationSettingB2U = threadSummary9.B2U();
                            EnumC34131dQ enumC34131dQ = ((notificationSettingB2U == null || notificationSettingB2U.A02()) && (iB2T == 0 || iB2T == 6)) ? EnumC34131dQ.A14 : EnumC34131dQ.A15;
                            int i7 = AbstractC93944aY.A00;
                            C141436jZ c141436jZ7 = new C141436jZ(notificationControlButton.A00.getResources().getString(2132029315));
                            MigColorScheme migColorScheme16 = notificationControlButton.A0B.A0E;
                            C24750yX.A0C(migColorScheme16);
                            c141436jZ7.A06 = migColorScheme16;
                            c141436jZ7.A00 = ((C45761zk) notificationControlButton.A05.A00.get()).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            c141436jZ7.A08 = "notification_control_button";
                            c141436jZ7.A09 = true;
                            c141436jZ7.A04 = new C94H(notificationControlButton, 0);
                            arrayList.add(new C114015Wm(c141436jZ7));
                            long j8 = c1ye2.A00;
                            if (Systrace.A0F(j8)) {
                                C0CT.A00(j8, 820237276);
                            }
                        }
                    }
                    if (C181858hA.A0F(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.communitymessaging.threadedreplies.titlebarbutton.options.ThreadedRepliesTitleBarOptionsButtonImpl", "getButtons");
                        ThreadedRepliesTitleBarOptionsButtonImpl threadedRepliesTitleBarOptionsButtonImpl = c181858hA.A04;
                        int i8 = AbstractC93944aY.A00;
                        C141436jZ c141436jZ8 = new C141436jZ(AbstractC93744aC.A0k(threadedRepliesTitleBarOptionsButtonImpl.A00.getResources(), 2132033623));
                        MigColorScheme migColorScheme17 = threadedRepliesTitleBarOptionsButtonImpl.A05.A0E;
                        C24750yX.A0C(migColorScheme17);
                        c141436jZ8.A06 = migColorScheme17;
                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                        C272118f.A01(67757);
                        c141436jZ8.A00 = c45761zkA0O.A04(C18N.A1X(C1CO.A0B(threadedRepliesTitleBarOptionsButtonImpl.A02, 0), 36320794666877781L) ? EnumC34131dQ.A2l : EnumC34131dQ.A2n);
                        c141436jZ8.A09 = true;
                        c141436jZ8.A08 = "community_threaded_replies_subthread_options_button";
                        c141436jZ8.A04 = new C94H(threadedRepliesTitleBarOptionsButtonImpl, 1);
                        arrayList.add(new C114015Wm(c141436jZ8));
                        C18P.A18(c1ye2);
                    }
                    if (C181858hA.A0G(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.communitymessaging.threadedreplies.titlebarbutton.subthreadlistbutton.SubThreadListButton", "getButtons");
                        SubThreadListButton subThreadListButton = c181858hA.A05;
                        int i9 = AbstractC93944aY.A00;
                        C141436jZ c141436jZ9 = new C141436jZ("");
                        MigColorScheme migColorScheme18 = subThreadListButton.A05.A0E;
                        C24750yX.A0C(migColorScheme18);
                        c141436jZ9.A06 = migColorScheme18;
                        c141436jZ9.A00 = ((C45761zk) C272118f.A01(16710)).A05(EnumC34131dQ.A7a, EnumC45771zl.SIZE_32);
                        c141436jZ9.A04 = new C94H(subThreadListButton, 2);
                        c141436jZ9.A08 = "sub_thread_list_entry_button";
                        ThreadSummary threadSummary10 = subThreadListButton.A03.A03;
                        if (threadSummary10 != null && (l = threadSummary10.A1d) != null && l.longValue() == 1) {
                            c141436jZ9.A03 = new C42271tO(1, "RED_DOT");
                        }
                        arrayList.add(new C114015Wm(c141436jZ9));
                        long j9 = c1ye2.A00;
                        if (Systrace.A0F(j9)) {
                            C0CT.A00(j9, 820237276);
                        }
                    }
                    if (C181858hA.A0R(c181858hA)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.threadsettings.threadviewentrypoint.implementation.ThreadSettingsButtonImplementation", "getButtons");
                        ThreadSettingsButtonImplementation threadSettingsButtonImplementation = c181858hA.A0G;
                        ThreadKey threadKey12 = c181858hA.A0Z;
                        ThreadViewColorScheme threadViewColorScheme4 = c181858hA.A0c;
                        C141416jX c141416jX = new C141416jX((C141396jV) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_threadviewentrypoint_longpresshandler_ThreadSettingsButtonLongPressHandlerSpec", "All", new Object[]{threadSettingsButtonImplementation.A01, threadKey12}));
                        arrayList.add(((C141426jY) threadSettingsButtonImplementation.A03.get()).A00(new AEY(ea0, threadSettingsButtonImplementation, 3), c141416jX.A01() ? new C94H(c141416jX, 8) : null, threadViewColorScheme4.A0E));
                        long j10 = c1ye2.A00;
                        if (Systrace.A0F(j10)) {
                            C0CT.A00(j10, 820237276);
                        }
                    }
                    while (arrayList.size() < C181858hA.A00(c181858hA)) {
                        arrayList.add(null);
                    }
                    c1ye2.A00();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        final AbstractC93944aY abstractC93944aY = (AbstractC93944aY) it.next();
                        if (abstractC93944aY != null) {
                            final ThreadSummary threadSummary11 = c60u2.A03;
                            c181838h8.A00.A00.get();
                            builder.add((Object) new AbstractC93944aY(fbUserSession2, threadKey2, threadSummary11, abstractC93944aY) { // from class: X.8hR
                                public final FbUserSession A00;
                                public final ThreadKey A01;
                                public final ThreadSummary A02;
                                public final AbstractC93944aY A03;

                                {
                                    this.A00 = fbUserSession2;
                                    this.A01 = threadKey2;
                                    this.A03 = abstractC93944aY;
                                    this.A02 = threadSummary11;
                                }

                                @Override // p000X.AbstractC93944aY
                                public C1GB A03(C41681s6 c41681s6, int i10, int i11) {
                                    C24750yX.A0G(c41681s6, 0);
                                    return this.A03.A03(c41681s6, i10, i11);
                                }

                                @Override // p000X.AbstractC93944aY
                                public String A04() {
                                    return AbstractC93764aE.A0b("MigTitleBarThreadDecorator(delegate=", this.A03.A04());
                                }

                                public boolean equals(Object obj2) {
                                    if (this != obj2) {
                                        if (obj2 instanceof C182028hR) {
                                            C182028hR c182028hR = (C182028hR) obj2;
                                            if (!C24750yX.areEqual(this.A01, c182028hR.A01) || !C24750yX.areEqual(this.A03, c182028hR.A03) || !C24750yX.areEqual(this.A02, c182028hR.A02)) {
                                            }
                                        }
                                        return false;
                                    }
                                    return true;
                                }

                                public int hashCode() {
                                    return Arrays.hashCode(new Object[]{this.A01, this.A03, this.A02});
                                }
                            });
                        }
                    }
                    immutableListM410of = builder.build();
                    C24750yX.A0C(immutableListM410of);
                    if (immutableListM410of.size() > 3) {
                        A02(this, immutableListM410of);
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                c1ye2.A00();
                throw th4;
            }
        }
        if (!C24750yX.areEqual(this.A09, immutableListM410of)) {
            this.A09 = immutableListM410of;
            A03(this, false, false);
        }
        A00();
        UpButtonConfig upButtonConfig = this.A0p.A02;
        C24750yX.A0C(upButtonConfig);
        if (!C24750yX.areEqual(this.A06, upButtonConfig)) {
            this.A06 = upButtonConfig;
            A03(this, false, false);
        }
        A03(this, false, false);
    }

    @Override // p000X.C60G
    public void DAj() {
        this.A0M = true;
        A00();
        this.A0M = false;
    }

    @Override // p000X.C60G
    public boolean isInitialized() {
        return this.A0v;
    }

    @Override // p000X.C60G
    public void onPause() {
        this.A0i.A00();
        C136566aj c136566aj = this.A0o;
        if (c136566aj != null) {
            C136556ai c136556ai = c136566aj.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c136556ai.A01;
            c1ye.A05("messaging.threadview.titlebar.TitleBarInterfaceSpec", "onThreadViewPause");
            try {
                if (C136556ai.A00(c136556ai)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.copresence.threadheader.copresencetitlebar.CopresenceTitleBarImplementation", "onThreadViewPause");
                    try {
                        try {
                            throw AnonymousClass001.A0R("titleBarSurface");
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

    @Override // p000X.C60G
    public void onResume() {
        this.A0i.A01();
        this.A0C = AbstractC879047q.A00(this.A0f.A0C);
    }
}
