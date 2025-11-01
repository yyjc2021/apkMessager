package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.appointments.plugins.consumerbooking.titlebarbutton.ThreadTitleBarPageAppointmentButton;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.threadviewbutton.BuyerViewCatalogButton;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.threadviewtitlebarchannelinvitebutton.ThreadViewTitleBarChannelInviteButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadviewbutton.plugins.notificationcontrol.implementation.NotificationControlButton;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.options.ThreadedRepliesTitleBarOptionsButtonImpl;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.subthreadlistbutton.SubThreadListButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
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
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8hA */
/* loaded from: classes5.dex */
public final class C181858hA {
    public ThreadTitleBarPageAppointmentButton A00;
    public BuyerViewCatalogButton A01;
    public ThreadViewTitleBarChannelInviteButtonImplementation A02;
    public NotificationControlButton A03;
    public ThreadedRepliesTitleBarOptionsButtonImpl A04;
    public SubThreadListButton A05;
    public TASEntrypointButton A06;
    public ThreadViewTitleBarQRScannerButtonImplementation A07;
    public NotificationButtonImplementation A08;
    public ReportBeforeJoiningButtonImplementation A09;
    public BroadcastChannelShareButtonImplementation A0A;
    public CallOptionsButtonImplementation A0B;
    public BICCallRequestButton A0C;
    public JoinCallButtonImplementation A0D;
    public VideoCallingButtonImplementation A0E;
    public VoipButtonImplementation A0F;
    public ThreadSettingsButtonImplementation A0G;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public final ThreadKey A0Z;
    public final C60U A0b;
    public final ThreadViewColorScheme A0c;
    public final Context A0d;
    public final C0X0 A0e;
    public final FbUserSession A0f;
    public final NavigationTrigger A0h;
    public final InterfaceC141096ir A0i;
    public final InterfaceC36401HRb A0j;
    public final C134296Sd A0k;
    public final Capabilities A0l;
    public final String A0m;
    public final C4H2 A0g = C1Y9.A02;
    public int A0H = -1;
    public final C1YE A0a = C1YE.A01;

    public C181858hA(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, InterfaceC141096ir interfaceC141096ir, ThreadViewColorScheme threadViewColorScheme, InterfaceC36401HRb interfaceC36401HRb, C134296Sd c134296Sd, Capabilities capabilities, String str) {
        this.A0d = context;
        this.A0f = fbUserSession;
        this.A0Z = threadKey;
        this.A0b = c60u;
        this.A0e = c0x0;
        this.A0l = capabilities;
        this.A0h = navigationTrigger;
        this.A0c = threadViewColorScheme;
        this.A0k = c134296Sd;
        this.A0i = interfaceC141096ir;
        this.A0m = str;
        this.A0j = interfaceC36401HRb;
    }

    public static int A00(C181858hA c181858hA) {
        int i = c181858hA.A0H;
        if (i == -1) {
            i = A0K(c181858hA) ? 1 : 0;
            if (A0I(c181858hA)) {
                i++;
            }
            if (A0J(c181858hA)) {
                i++;
            }
            if (A0L(c181858hA)) {
                i++;
            }
            if (A0H(c181858hA)) {
                i++;
            }
            if (A0Q(c181858hA)) {
                i++;
            }
            if (A0N(c181858hA)) {
                i++;
            }
            if (A0P(c181858hA)) {
                i++;
            }
            if (A0O(c181858hA)) {
                i++;
            }
            if (A0M(c181858hA)) {
                i++;
            }
            if (A0C(c181858hA)) {
                i++;
            }
            if (A0B(c181858hA)) {
                i++;
            }
            if (A0D(c181858hA)) {
                i++;
            }
            if (A0E(c181858hA)) {
                i++;
            }
            if (A0F(c181858hA)) {
                i++;
            }
            if (A0G(c181858hA)) {
                i++;
            }
            if (A0R(c181858hA)) {
                i++;
            }
            c181858hA.A0H = i;
        }
        return i;
    }

    @NeverInline
    public static ThreadTitleBarPageAppointmentButton A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        C18P.A1J(context, threadViewColorScheme);
        ThreadTitleBarPageAppointmentButton threadTitleBarPageAppointmentButton = new ThreadTitleBarPageAppointmentButton();
        threadTitleBarPageAppointmentButton.A00 = context;
        threadTitleBarPageAppointmentButton.A02 = threadKey;
        threadTitleBarPageAppointmentButton.A04 = threadViewColorScheme;
        threadTitleBarPageAppointmentButton.A03 = c60u;
        threadTitleBarPageAppointmentButton.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadTitleBarPageAppointmentButton;
    }

    @NeverInline
    public static final C57236SjN A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC36401HRb interfaceC36401HRb, Capabilities capabilities) {
        TA0 ta0 = (TA0) C1Y5.A00("com_facebook_messaging_communitymessaging_threadedreplies_plugins_interfaces_titlebaroptionsmenuitem_ThreadedRepliesTitleBarOptionsMenuItemInterfaceSpec", "All", new Object[]{context, threadSummary, c0x0, capabilities, interfaceC141096ir, interfaceC36401HRb, fbUserSession});
        C57236SjN c57236SjN = new C57236SjN();
        c57236SjN.A00 = ta0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57236SjN;
    }

    @NeverInline
    public static ThreadedRepliesTitleBarOptionsButtonImpl A03(Context context, C0X0 c0x0, FbUserSession fbUserSession, C60U c60u, InterfaceC141096ir interfaceC141096ir, ThreadViewColorScheme threadViewColorScheme, InterfaceC36401HRb interfaceC36401HRb, Capabilities capabilities) {
        C24750yX.A0G(threadViewColorScheme, 3);
        ThreadedRepliesTitleBarOptionsButtonImpl threadedRepliesTitleBarOptionsButtonImpl = new ThreadedRepliesTitleBarOptionsButtonImpl();
        threadedRepliesTitleBarOptionsButtonImpl.A00 = context;
        threadedRepliesTitleBarOptionsButtonImpl.A03 = c60u;
        threadedRepliesTitleBarOptionsButtonImpl.A05 = threadViewColorScheme;
        threadedRepliesTitleBarOptionsButtonImpl.A01 = c0x0;
        threadedRepliesTitleBarOptionsButtonImpl.A07 = capabilities;
        threadedRepliesTitleBarOptionsButtonImpl.A04 = interfaceC141096ir;
        threadedRepliesTitleBarOptionsButtonImpl.A06 = interfaceC36401HRb;
        threadedRepliesTitleBarOptionsButtonImpl.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadedRepliesTitleBarOptionsButtonImpl;
    }

    @NeverInline
    public static ThreadSummary A04(ThreadKey threadKey) {
        C2MQ c2mq = new C2MQ();
        c2mq.A0i = threadKey;
        c2mq.A0c = EnumC28011By.A0S;
        return new ThreadSummary(c2mq);
    }

    @NeverInline
    public static ReportBeforeJoiningButtonImplementation A05(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        C18Q.A0W(threadViewColorScheme, context, threadKey);
        AbstractC93754aD.A1M(c0x0, fbUserSession);
        ReportBeforeJoiningButtonImplementation reportBeforeJoiningButtonImplementation = new ReportBeforeJoiningButtonImplementation();
        reportBeforeJoiningButtonImplementation.A05 = threadViewColorScheme;
        reportBeforeJoiningButtonImplementation.A00 = context;
        reportBeforeJoiningButtonImplementation.A03 = threadKey;
        reportBeforeJoiningButtonImplementation.A04 = c60u;
        reportBeforeJoiningButtonImplementation.A01 = c0x0;
        reportBeforeJoiningButtonImplementation.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return reportBeforeJoiningButtonImplementation;
    }

    @NeverInline
    public static BroadcastChannelShareButtonImplementation A06(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        C18Q.A0W(threadViewColorScheme, threadKey, context);
        BroadcastChannelShareButtonImplementation broadcastChannelShareButtonImplementation = new BroadcastChannelShareButtonImplementation();
        broadcastChannelShareButtonImplementation.A04 = threadViewColorScheme;
        broadcastChannelShareButtonImplementation.A02 = threadKey;
        broadcastChannelShareButtonImplementation.A00 = context;
        broadcastChannelShareButtonImplementation.A03 = c60u;
        broadcastChannelShareButtonImplementation.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return broadcastChannelShareButtonImplementation;
    }

    public static CallOptionsButtonImplementation A07(Context context, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, ThreadViewColorScheme threadViewColorScheme, Capabilities capabilities, String str) {
        C24750yX.A0G(threadViewColorScheme, 8);
        CallOptionsButtonImplementation callOptionsButtonImplementation = new CallOptionsButtonImplementation();
        callOptionsButtonImplementation.A00 = context;
        callOptionsButtonImplementation.A01 = fbUserSession;
        callOptionsButtonImplementation.A0B = threadKey;
        callOptionsButtonImplementation.A0D = c60u;
        callOptionsButtonImplementation.A0F = capabilities;
        callOptionsButtonImplementation.A0C = navigationTrigger;
        callOptionsButtonImplementation.A0G = str;
        callOptionsButtonImplementation.A0E = threadViewColorScheme;
        callOptionsButtonImplementation.A08 = C273318u.A00(66873);
        callOptionsButtonImplementation.A07 = C273318u.A00(66967);
        callOptionsButtonImplementation.A0A = C273318u.A00(66966);
        callOptionsButtonImplementation.A09 = C273318u.A01(context, 66965);
        callOptionsButtonImplementation.A06 = C273318u.A01(context, 69059);
        callOptionsButtonImplementation.A04 = C273318u.A00(67294);
        callOptionsButtonImplementation.A05 = C273318u.A00(100203);
        callOptionsButtonImplementation.A03 = C273318u.A00(68454);
        callOptionsButtonImplementation.A02 = C273518x.A00(131187);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return callOptionsButtonImplementation;
    }

    @NeverInline
    public static BICCallRequestButton A08(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewColorScheme threadViewColorScheme) {
        AbstractC93764aE.A0k(2, threadViewColorScheme, context, c0x0);
        BICCallRequestButton bICCallRequestButton = new BICCallRequestButton();
        bICCallRequestButton.A02 = fbUserSession;
        bICCallRequestButton.A05 = threadViewColorScheme;
        bICCallRequestButton.A00 = context;
        bICCallRequestButton.A01 = c0x0;
        bICCallRequestButton.A04 = threadKey;
        bICCallRequestButton.A03 = AbstractC165607oQ.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bICCallRequestButton;
    }

    public static JoinCallButtonImplementation A09(Context context, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, ThreadViewColorScheme threadViewColorScheme, String str) {
        C24750yX.A0G(threadViewColorScheme, 7);
        JoinCallButtonImplementation joinCallButtonImplementation = new JoinCallButtonImplementation();
        joinCallButtonImplementation.A00 = context;
        joinCallButtonImplementation.A01 = fbUserSession;
        joinCallButtonImplementation.A08 = threadKey;
        joinCallButtonImplementation.A0A = c60u;
        joinCallButtonImplementation.A09 = navigationTrigger;
        joinCallButtonImplementation.A0C = str;
        joinCallButtonImplementation.A0B = threadViewColorScheme;
        joinCallButtonImplementation.A06 = C273318u.A00(66873);
        joinCallButtonImplementation.A05 = AbstractC29061Hl.A02(fbUserSession, 66124);
        joinCallButtonImplementation.A03 = C273318u.A00(67294);
        joinCallButtonImplementation.A07 = C273518x.A00(100108);
        joinCallButtonImplementation.A04 = C273318u.A00(100203);
        joinCallButtonImplementation.A02 = C273318u.A00(68454);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return joinCallButtonImplementation;
    }

    public static final boolean A0A(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C80183nt c80183nt, C60U c60u, Capabilities capabilities) {
        C24750yX.A0G(threadSummary, 2);
        C24750yX.A0G(c80183nt, 6);
        return C80183nt.A00(fbUserSession, threadKey) || (capabilities.A00(25) && !c80183nt.A02(fbUserSession, threadSummary, c60u.A05, false, false, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00b9 A[Catch: Exception -> 0x00c5, all -> 0x00cb, TryCatch #3 {Exception -> 0x00c5, blocks: (B:63:0x0013, B:65:0x001b, B:79:0x005f, B:81:0x0076, B:83:0x0087, B:85:0x0093, B:87:0x009d, B:89:0x00a1, B:91:0x00ac, B:93:0x00bb, B:92:0x00b9, B:66:0x0020, B:68:0x0026, B:70:0x002a, B:71:0x002f, B:77:0x0057, B:74:0x0035, B:76:0x0054, B:97:0x00c1, B:98:0x00c4), top: B:114:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0B(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        C99A c99a;
        if (c181858hA.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.appointments.consumerbooking.titlebarbutton.ThreadTitleBarPageAppointmentButton");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.appointments.plugins.consumerbooking.AppointmentsConsumerbookingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181948hJ.A00;
                        if (i2 != i || (bool = AbstractC181948hJ.A01) == null) {
                            if (AbstractC181948hJ.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.appointments.consumerbooking.AppointmentsConsumerbookingKillSwitch");
                                try {
                                    try {
                                        AbstractC181948hJ.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322143285299802L));
                                        AbstractC181948hJ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC181948hJ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = c181858hA.A0Z;
                        C60U c60u = c181858hA.A0b;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(threadKey, 0);
                        C24750yX.A0G(c60u, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        if (threadKey.A1F()) {
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                            if (mobileConfigUnsafeContext.Ac4(36322482587782040L) || (c99a = (C99A) c60u.A06.A01(C99A.class)) == null || !(c99a.A00.equals(EnumC198309Yl.BOOK_NOW) || (c99a.A01 && mobileConfigUnsafeContext.Ac4(36320390938640692L)))) {
                                obj = C1Y5.A03;
                            } else {
                                c181858hA.A00 = A01(c181858hA.A0d, fbUserSession, threadKey, c60u, c181858hA.A0c);
                                obj = C1Y5.A02;
                            }
                            c181858hA.A0I = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e2) {
                    c181858hA.A0I = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0074 A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #0 {Exception -> 0x0087, blocks: (B:50:0x0013, B:52:0x001b, B:60:0x0035, B:62:0x0057, B:71:0x0077, B:72:0x0084, B:63:0x005e, B:65:0x0062, B:67:0x006f, B:70:0x0074, B:53:0x0020, B:55:0x0026, B:57:0x002a, B:58:0x002f), top: B:86:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0C(C181858hA c181858hA) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        C181938hI c181938hI;
        boolean zA002;
        if (c181858hA.A0J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.business.bmcconversionfoundations.buyerviewcatalog.entrypoint.threadviewbutton.BuyerViewCatalogButton");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.BuyerViewCatalogEntrypointKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181928hH.A00 != i || (bool = AbstractC181928hH.A01) == null) ? AbstractC181928hH.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(c60u, 0);
                        C24750yX.A0G(capabilities, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317852613030938L)) {
                            zA002 = capabilities.A00(188);
                        } else {
                            if (c60u != C60U.A0A && (c181938hI = (C181938hI) c60u.A06.A02(null, C181938hI.class)) != null) {
                                zA002 = c181938hI.A00;
                            }
                            obj = C1Y5.A03;
                            c181858hA.A0J = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                        if (zA002) {
                            c181858hA.A01 = new BuyerViewCatalogButton(c181858hA.A0d, fbUserSession, c60u, c181858hA.A0c);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c181858hA.A0J = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0073 A[Catch: Exception -> 0x0088, all -> 0x008e, TryCatch #0 {Exception -> 0x0088, blocks: (B:49:0x0013, B:51:0x001b, B:57:0x0033, B:59:0x003d, B:61:0x005a, B:63:0x0060, B:69:0x0076, B:70:0x0085, B:68:0x0073, B:52:0x0020, B:54:0x0028, B:55:0x002d), top: B:84:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(C181858hA c181858hA) {
        boolean zBooleanValue;
        Object obj;
        if (c181858hA.A0K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.communitymessaging.channelinvite.threadviewtitlebarchannelinvitebutton.ThreadViewTitleBarChannelInviteButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.communitymessaging.plugins.channelinvite.CommunitymessagingChannelinviteKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC181958hK.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC181958hK.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C60U c60u = c181858hA.A0b;
                        C24750yX.A0G(c60u, 0);
                        ThreadSummary threadSummary = c60u.A03;
                        if (threadSummary != null) {
                            AbstractC272018e.A05(68063);
                            ThreadKey threadKey = threadSummary.A0i;
                            C24750yX.A0C(threadKey);
                            long j = threadSummary.A06;
                            ThreadKey threadKey2 = threadSummary.A0g;
                            HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                            boolean zA01 = AbstractC181978hM.A01(heterogeneousMapB06);
                            boolean zA00 = AbstractC181978hM.A00(heterogeneousMapB06);
                            if (threadKey2 == null || !threadKey.A17() || !C1289065j.A01(Long.valueOf(threadKey2.A0w()), j) || zA01 || zA00) {
                                obj = C1Y5.A03;
                            } else {
                                c181858hA.A02 = new ThreadViewTitleBarChannelInviteButtonImplementation(c181858hA.A0d, c181858hA.A0f, c60u, c181858hA.A0c);
                                obj = C1Y5.A02;
                            }
                            c181858hA.A0K = obj;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0K = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x007d A[Catch: Exception -> 0x00b2, all -> 0x00b8, TRY_ENTER, TryCatch #4 {Exception -> 0x00b2, blocks: (B:70:0x0013, B:72:0x001b, B:86:0x0050, B:88:0x0065, B:90:0x0069, B:92:0x0071, B:98:0x0080, B:100:0x0086, B:108:0x00b1, B:102:0x0095, B:103:0x00a8, B:97:0x007d, B:73:0x0020, B:75:0x0026, B:77:0x002a, B:78:0x002f, B:84:0x0048, B:81:0x0035, B:83:0x0045, B:107:0x00ae), top: B:124:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c181858hA.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.communitymessaging.threadviewbutton.notificationcontrol.implementation.NotificationControlButton");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.communitymessaging.plugins.threadviewbutton.plugins.notificationcontrol.CommunitymessagingThreadviewbuttonNotificationcontrolKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181988hN.A00;
                        if (i2 != i || (bool = AbstractC181988hN.A01) == null) {
                            if (AbstractC181988hN.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.threadviewbutton.notificationcontrol.CommunitymessagingThreadviewbuttonNotificationcontrolKillSwitch");
                                try {
                                    try {
                                        AbstractC181988hN.A01 = true;
                                        AbstractC181988hN.A00 = i;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC181988hN.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C60U c60u = c181858hA.A0b;
                        Context context = c181858hA.A0d;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(c60u, 0);
                        C24750yX.A0G(fbUserSession, 2);
                        ThreadSummary threadSummary = c60u.A03;
                        if (threadSummary == null || !threadSummary.A2W) {
                            obj = C1Y5.A03;
                            c181858hA.A0L = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            ThreadKey threadKey = threadSummary.A0i;
                            if (!ThreadKey.A0a(threadKey)) {
                                if (threadKey.A1I()) {
                                    try {
                                        C272118f.A01(67757);
                                        if (!C113005Rn.A00(fbUserSession) || !C18N.A1X(C1CO.A08(), 36320794666812244L)) {
                                        }
                                        c181858hA.A0L = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                obj = C1Y5.A03;
                                c181858hA.A0L = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                            c181858hA.A03 = new NotificationControlButton(context, c181858hA.A0e, fbUserSession, c181858hA.A0Z, c60u, c181858hA.A0i, c181858hA.A0c, c181858hA.A0k);
                            obj = C1Y5.A02;
                            c181858hA.A0L = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    c181858hA.A0L = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th3) {
                C18P.A17(c1ye);
                throw th3;
            }
        }
        return c181858hA.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00ad A[Catch: Exception -> 0x00b2, all -> 0x00b8, TryCatch #1 {Exception -> 0x00b2, blocks: (B:49:0x0015, B:51:0x001d, B:59:0x0037, B:61:0x0064, B:63:0x006f, B:65:0x007b, B:67:0x008a, B:69:0x00a2, B:71:0x00af, B:70:0x00ad, B:52:0x0022, B:54:0x0028, B:56:0x002c, B:57:0x0031), top: B:85:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(C181858hA c181858hA) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181858hA.A0M == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.communitymessaging.threadedreplies.titlebarbutton.options.ThreadedRepliesTitleBarOptionsButtonImpl");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.CommunitymessagingThreadedrepliesTitlebarbuttonKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181998hO.A00 != i || (bool = AbstractC181998hO.A01) == null) ? AbstractC181998hO.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c181858hA.A0d;
                        C60U c60u = c181858hA.A0b;
                        C0X0 c0x0 = c181858hA.A0e;
                        Capabilities capabilities = c181858hA.A0l;
                        InterfaceC141096ir interfaceC141096ir = c181858hA.A0i;
                        InterfaceC36401HRb interfaceC36401HRb = c181858hA.A0j;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(c60u, 1);
                        C24750yX.A0G(c0x0, 2);
                        C24750yX.A0G(capabilities, 3);
                        C24750yX.A0G(interfaceC141096ir, 4);
                        C24750yX.A0G(interfaceC36401HRb, 5);
                        C24750yX.A0G(fbUserSession, 6);
                        ThreadSummary threadSummary = c60u.A03;
                        if (threadSummary != null) {
                            ThreadKey threadKey = threadSummary.A0i;
                            C24750yX.A0C(threadKey);
                            if (threadKey.A1I()) {
                                C272118f.A01(67757);
                                if (C113005Rn.A00(fbUserSession) && C18N.A1X(C1CO.A08(), 36320794665763659L) && A02(context, c0x0, fbUserSession, threadSummary, interfaceC141096ir, interfaceC36401HRb, capabilities).A00().length != 0) {
                                    c181858hA.A04 = A03(context, c0x0, fbUserSession, c60u, interfaceC141096ir, c181858hA.A0c, interfaceC36401HRb, capabilities);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                c181858hA.A0M = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0M = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0074 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #0 {Exception -> 0x0079, blocks: (B:46:0x0013, B:48:0x001b, B:56:0x0035, B:58:0x0054, B:60:0x005c, B:62:0x0062, B:64:0x0076, B:63:0x0074, B:49:0x0020, B:51:0x0026, B:53:0x002a, B:54:0x002f), top: B:78:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0G(C181858hA c181858hA) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181858hA.A0N == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.communitymessaging.threadedreplies.titlebarbutton.subthreadlistbutton.SubThreadListButton");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.CommunitymessagingThreadedrepliesTitlebarbuttonKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181998hO.A00 != i || (bool = AbstractC181998hO.A01) == null) ? AbstractC181998hO.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c181858hA.A0f;
                        ThreadKey threadKey = c181858hA.A0Z;
                        Capabilities capabilities = c181858hA.A0l;
                        Context context = c181858hA.A0d;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0G(threadKey, 1);
                        C24750yX.A0G(capabilities, 2);
                        C272118f.A01(67757);
                        if (C113005Rn.A00(fbUserSession) && capabilities.A00(195) && !threadKey.A1I()) {
                            c181858hA.A05 = new SubThreadListButton(context, fbUserSession, c181858hA.A0b, c181858hA.A0i, c181858hA.A0c, c181858hA.A0k);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c181858hA.A0N = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0N = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006d A[Catch: Exception -> 0x0072, all -> 0x0078, TryCatch #1 {Exception -> 0x0072, blocks: (B:43:0x0013, B:45:0x001b, B:53:0x0035, B:55:0x0050, B:57:0x005f, B:59:0x006f, B:58:0x006d, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:73:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0H(C181858hA c181858hA) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181858hA.A0O == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.nativepagereply.biimthreadactionsystem.entrypoint.TASEntrypointButton");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.ThreadActionSystemKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass283.A00 != i || (bool = AnonymousClass283.A01) == null) ? AnonymousClass283.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C60U c60u = c181858hA.A0b;
                        ThreadKey threadKey = c181858hA.A0Z;
                        Context context = c181858hA.A0d;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(c60u, 0);
                        C24750yX.A0G(threadKey, 1);
                        C24750yX.A0G(context, 2);
                        C24750yX.A0G(fbUserSession, 3);
                        if (c60u == C60U.A0A || !((C41H) AbstractC272018e.A05(68085)).A01(fbUserSession, threadKey)) {
                            obj = C1Y5.A03;
                        } else {
                            c181858hA.A06 = new TASEntrypointButton(context, c181858hA.A0e, fbUserSession, threadKey, c60u, c181858hA.A0c);
                            obj = C1Y5.A02;
                        }
                        c181858hA.A0O = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0O = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0055 A[Catch: Exception -> 0x0076, all -> 0x007c, TryCatch #0 {Exception -> 0x0076, blocks: (B:51:0x0013, B:53:0x001b, B:59:0x0033, B:61:0x0046, B:64:0x004e, B:69:0x0058, B:71:0x005c, B:73:0x0064, B:74:0x0073, B:68:0x0055, B:54:0x0020, B:56:0x0028, B:57:0x002d), top: B:88:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0I(C181858hA c181858hA) {
        boolean zBooleanValue;
        Object obj;
        Capabilities capabilities;
        if (c181858hA.A0P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.payments.core.qrscannerbutton.ThreadViewTitleBarQRScannerButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC182518iQ.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182518iQ.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C60U c60u = c181858hA.A0b;
                        C24750yX.A0G(c60u, 0);
                        User user = (User) c60u.A06.A02("otherUser", null);
                        if (user != null) {
                            boolean z = user.A0D();
                            ThreadSummary threadSummary = c60u.A03;
                            if (threadSummary == null || !z || (capabilities = threadSummary.A13) == null || !capabilities.A00(265)) {
                                obj = C1Y5.A03;
                            } else {
                                c181858hA.A07 = new ThreadViewTitleBarQRScannerButtonImplementation(c181858hA.A0d, c181858hA.A0f, c60u, c181858hA.A0c);
                                obj = C1Y5.A02;
                            }
                            c181858hA.A0P = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x007b A[Catch: Exception -> 0x0080, all -> 0x0086, TryCatch #0 {Exception -> 0x0080, blocks: (B:52:0x0013, B:54:0x001b, B:60:0x0033, B:62:0x003e, B:64:0x0044, B:66:0x0048, B:68:0x004c, B:70:0x0054, B:72:0x005a, B:74:0x006b, B:76:0x007d, B:75:0x007b, B:55:0x0020, B:57:0x0028, B:58:0x002d), top: B:90:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0J(C181858hA c181858hA) {
        boolean zBooleanValue;
        Object obj;
        Capabilities capabilities;
        if (c181858hA.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.publicchats.threadview.threadviewbutton.NotificationButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        Context context = c181858hA.A0d;
                        C60U c60u = c181858hA.A0b;
                        C24750yX.A0G(c60u, 1);
                        ThreadSummary threadSummary = c60u.A03;
                        if (threadSummary == null || !C2TH.A04(threadSummary) || !threadSummary.A2W || (capabilities = threadSummary.A13) == null || !capabilities.A00(19) || (C2TH.A07(threadSummary) && !(!((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary)))) {
                            obj = C1Y5.A03;
                        } else {
                            c181858hA.A08 = new NotificationButtonImplementation(context, c181858hA.A0f, c181858hA.A0Z, c60u, c181858hA.A0c);
                            obj = C1Y5.A02;
                        }
                        c181858hA.A0Q = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0Q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0044 A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:44:0x0013, B:46:0x001b, B:52:0x0033, B:57:0x0047, B:59:0x004b, B:60:0x005d, B:56:0x0044, B:47:0x0020, B:49:0x0028, B:50:0x002d), top: B:74:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0K(C181858hA c181858hA) {
        boolean zBooleanValue;
        Object obj;
        if (c181858hA.A0R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.publicchats.threadview.threadviewbutton.reportbeforejoiningbutton.ReportBeforeJoiningButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C60U c60u = c181858hA.A0b;
                        C24750yX.A0G(c60u, 0);
                        ThreadSummary threadSummary = c60u.A03;
                        if (!C2TH.A04(threadSummary) || threadSummary == null || threadSummary.A2W) {
                            obj = C1Y5.A03;
                        } else {
                            c181858hA.A09 = A05(c181858hA.A0d, c181858hA.A0e, c181858hA.A0f, c181858hA.A0Z, c60u, c181858hA.A0c);
                            obj = C1Y5.A02;
                        }
                        c181858hA.A0R = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0R = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0082 A[Catch: Exception -> 0x0094, all -> 0x009a, TryCatch #2 {Exception -> 0x0094, blocks: (B:52:0x0013, B:54:0x001b, B:60:0x0033, B:63:0x0057, B:75:0x0085, B:76:0x0091, B:66:0x0069, B:69:0x0071, B:71:0x0075, B:65:0x0068, B:74:0x0082, B:55:0x0020, B:57:0x0028, B:58:0x002d), top: B:92:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0L(C181858hA c181858hA) {
        boolean zBooleanValue;
        Object obj;
        long j;
        boolean zA1X;
        if (c181858hA.A0S == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.publicchats.threadview.threadviewbutton.sharebutton.BroadcastChannelShareButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        Context context = c181858hA.A0d;
                        C60U c60u = c181858hA.A0b;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(c60u, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C271918d c271918d = new C271918d(100163);
                        ThreadSummary threadSummary = c60u.A03;
                        if (C2TH.A0A(threadSummary)) {
                            zA1X = C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787623765L);
                        } else {
                            if (C2TH.A07(threadSummary) && threadSummary != null && threadSummary.A2W) {
                                zA1X = ((C113355Tl) c271918d.get()).A09(threadSummary);
                            }
                            obj = C1Y5.A03;
                            c181858hA.A0S = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                        if (zA1X) {
                            c181858hA.A0A = A06(context, fbUserSession, c181858hA.A0Z, c60u, c181858hA.A0c);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c181858hA.A0S = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0S = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c9 A[Catch: Exception -> 0x00d5, all -> 0x00db, TryCatch #3 {Exception -> 0x00d5, blocks: (B:62:0x0015, B:64:0x001d, B:78:0x0052, B:80:0x0073, B:82:0x0077, B:83:0x007b, B:85:0x008a, B:87:0x00ae, B:89:0x00ba, B:91:0x00cb, B:90:0x00c9, B:65:0x0022, B:67:0x0028, B:69:0x002c, B:70:0x0031, B:76:0x004a, B:73:0x0037, B:75:0x0047, B:95:0x00d1, B:96:0x00d4), top: B:112:0x0015, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0M(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c181858hA.A0T == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.rtc.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.RtcThreadviewbuttonCalloptionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181918hG.A00;
                        if (i2 != i || (bool = AbstractC181918hG.A01) == null) {
                            if (AbstractC181918hG.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.rtc.threadviewbutton.calloptions.RtcThreadviewbuttonCalloptionsKillSwitch");
                                try {
                                    try {
                                        AbstractC181918hG.A01 = true;
                                        AbstractC181918hG.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC181918hG.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c181858hA.A0d;
                        ThreadKey threadKey = c181858hA.A0Z;
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(threadKey, 1);
                        C24750yX.A0G(c60u, 2);
                        C24750yX.A0G(capabilities, 3);
                        C24750yX.A0G(fbUserSession, 4);
                        if (c60u == C60U.A0A) {
                            obj = C1Y5.A03;
                            c181858hA.A0T = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            ThreadSummary threadSummaryA04 = c60u.A03;
                            if (threadSummaryA04 == null) {
                                threadSummaryA04 = A04(threadKey);
                            }
                            if (!((C2PF) C272118f.A01(100108)).A01(fbUserSession, threadSummaryA04)) {
                                C80183nt c80183nt = (C80183nt) AbstractC272018e.A05(66967);
                                Integer num = C1C7.A00;
                                C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68219);
                                if (A0A(fbUserSession, threadKey, threadSummaryA04, c80183nt, c60u, capabilities) && ((C5TU) c29931Lm.get()).A00()) {
                                    c181858hA.A0B = A07(context, fbUserSession, threadKey, c181858hA.A0h, c60u, c181858hA.A0c, capabilities, c181858hA.A0m);
                                    obj = C1Y5.A02;
                                }
                                c181858hA.A0T = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    c181858hA.A0T = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00fb A[Catch: Exception -> 0x012a, all -> 0x0130, TryCatch #3 {Exception -> 0x012a, blocks: (B:82:0x0013, B:84:0x001b, B:98:0x005f, B:100:0x0074, B:102:0x0078, B:103:0x007c, B:105:0x008b, B:107:0x009a, B:110:0x00ab, B:112:0x00ba, B:114:0x00c2, B:116:0x00ca, B:118:0x00de, B:123:0x00fe, B:121:0x00f4, B:131:0x0129, B:130:0x0123, B:124:0x010d, B:125:0x0119, B:122:0x00fb, B:85:0x0020, B:87:0x0026, B:89:0x002a, B:90:0x002f, B:96:0x0057, B:93:0x0035, B:95:0x0054, B:129:0x011f), top: B:145:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0N(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c181858hA.A0U == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.rtc.threadviewbutton.callrequest.implementation.BICCallRequestButton");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.rtc.plugins.threadviewbutton.callrequest.BICCallRequestKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181878hC.A00;
                        if (i2 != i || (bool = AbstractC181878hC.A01) == null) {
                            if (AbstractC181878hC.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.rtc.threadviewbutton.callrequest.BICCallRequestKillSwitch");
                                try {
                                    try {
                                        AbstractC181878hC.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313570534235513L));
                                        AbstractC181878hC.A00 = i;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC181878hC.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadKey threadKey = c181858hA.A0Z;
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        Context context = c181858hA.A0d;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(threadKey, 0);
                        AbstractC165637oT.A11(1, c60u, capabilities, fbUserSession);
                        if (c60u == C60U.A0A) {
                            obj = C1Y5.A03;
                            c181858hA.A0U = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            ThreadSummary threadSummaryA04 = c60u.A03;
                            if (threadSummaryA04 == null) {
                                threadSummaryA04 = A04(threadKey);
                            }
                            C80183nt c80183nt = (C80183nt) AbstractC272018e.A05(66967);
                            if (!C80183nt.A00(fbUserSession, threadKey)) {
                                if (!((C2PF) C272118f.A01(100108)).A01(fbUserSession, threadSummaryA04)) {
                                    boolean zA00 = capabilities.A00(200);
                                    boolean zA02 = c80183nt.A02(fbUserSession, threadSummaryA04, c60u.A05, false, false, true);
                                    if (zA00 && !zA02 && C18N.A1X(C1CO.A08(), 36313570534235513L)) {
                                        String strA0q = AbstractC165617oR.A0q(threadKey.A05);
                                        if (strA0q == null) {
                                            throw AnonymousClass001.A0P("viewerUserId should not be null");
                                        }
                                        String strA0q2 = AbstractC165617oR.A0q(threadKey.A02);
                                        if (strA0q2 == null) {
                                            throw AnonymousClass001.A0P("otherUserId should not be null");
                                        }
                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1027));
                                        if (c62112rgA0A.isSampled()) {
                                            try {
                                                AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(strA0q));
                                                c62112rgA0A.A6X("user_id", C18O.A0c(strA0q2));
                                                c62112rgA0A.Beo();
                                            } catch (NumberFormatException e2) {
                                                C18960nH.A0N("BICCallRequestButton", "logCallConsentButtonImpressionEvent failed with exception! pageId:%s userId:%s Exception:%s", strA0q, strA0q2, e2.getMessage());
                                            }
                                        }
                                    }
                                }
                                obj = C1Y5.A03;
                                c181858hA.A0U = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                            c181858hA.A0C = A08(context, c181858hA.A0e, fbUserSession, threadKey, c181858hA.A0c);
                            obj = C1Y5.A02;
                            c181858hA.A0U = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e3) {
                    c181858hA.A0U = C1Y5.A03;
                    throw e3;
                }
            } catch (Throwable th2) {
                C18P.A17(c1ye);
                throw th2;
            }
        }
        return c181858hA.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b4 A[Catch: Exception -> 0x00d2, all -> 0x00d8, TryCatch #3 {Exception -> 0x00d2, blocks: (B:67:0x0014, B:69:0x001c, B:83:0x0051, B:85:0x0072, B:87:0x0076, B:88:0x007a, B:90:0x0089, B:92:0x00a0, B:94:0x00a8, B:99:0x00b7, B:100:0x00c8, B:95:0x00ad, B:98:0x00b4, B:70:0x0021, B:72:0x0027, B:74:0x002b, B:75:0x0030, B:81:0x0049, B:78:0x0036, B:80:0x0046, B:104:0x00ce, B:105:0x00d1), top: B:121:0x0014, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0O(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c181858hA.A0V == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.rtc.threadviewbutton.joincall.implementation.JoinCallButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.rtc.plugins.threadviewbutton.joincall.RtcThreadviewbuttonJoincallKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181908hF.A00;
                        if (i2 != i || (bool = AbstractC181908hF.A01) == null) {
                            if (AbstractC181908hF.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.rtc.threadviewbutton.joincall.RtcThreadviewbuttonJoincallKillSwitch");
                                try {
                                    try {
                                        AbstractC181908hF.A01 = true;
                                        AbstractC181908hF.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC181908hF.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c181858hA.A0d;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        ThreadKey threadKey = c181858hA.A0Z;
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(threadKey, 2);
                        C24750yX.A0G(c60u, 3);
                        C24750yX.A0G(capabilities, 4);
                        if (c60u == C60U.A0A) {
                            obj = C1Y5.A03;
                            c181858hA.A0V = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            ThreadSummary threadSummaryA04 = c60u.A03;
                            if (threadSummaryA04 == null) {
                                threadSummaryA04 = A04(threadKey);
                            }
                            if (((C2PF) C272118f.A01(100108)).A01(fbUserSession, threadSummaryA04)) {
                                C80183nt c80183nt = (C80183nt) AbstractC272018e.A05(66967);
                                String str = threadSummaryA04.BJ5().A01;
                                if ((str == C18M.A00(40) || str == C18M.A00(39)) ? AbstractC181898hE.A00(context, fbUserSession, threadKey, threadSummaryA04, c80183nt, c60u, capabilities) : A0A(fbUserSession, threadKey, threadSummaryA04, c80183nt, c60u, capabilities)) {
                                    c181858hA.A0D = A09(context, fbUserSession, threadKey, c181858hA.A0h, c60u, c181858hA.A0c, c181858hA.A0m);
                                    obj = C1Y5.A02;
                                }
                                c181858hA.A0V = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    c181858hA.A0V = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00be A[Catch: Exception -> 0x00ca, all -> 0x00d0, TryCatch #2 {Exception -> 0x00ca, blocks: (B:62:0x0014, B:64:0x001c, B:78:0x0051, B:80:0x0072, B:82:0x0076, B:83:0x007a, B:85:0x0089, B:87:0x00a2, B:89:0x00ae, B:91:0x00c0, B:90:0x00be, B:65:0x0021, B:67:0x0027, B:69:0x002b, B:70:0x0030, B:76:0x0049, B:73:0x0036, B:75:0x0046, B:95:0x00c6, B:96:0x00c9), top: B:110:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0P(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c181858hA.A0W == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.rtc.threadviewbutton.videocalling.implementation.VideoCallingButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.rtc.plugins.threadviewbutton.videocalling.RtcThreadviewbuttonVideocallingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181888hD.A00;
                        if (i2 != i || (bool = AbstractC181888hD.A01) == null) {
                            if (AbstractC181888hD.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.rtc.threadviewbutton.videocalling.RtcThreadviewbuttonVideocallingKillSwitch");
                                try {
                                    try {
                                        AbstractC181888hD.A01 = true;
                                        AbstractC181888hD.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC181888hD.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c181858hA.A0d;
                        ThreadKey threadKey = c181858hA.A0Z;
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(threadKey, 1);
                        C24750yX.A0G(c60u, 2);
                        C24750yX.A0G(capabilities, 3);
                        C24750yX.A0G(fbUserSession, 4);
                        if (c60u == C60U.A0A) {
                            obj = C1Y5.A03;
                            c181858hA.A0W = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            ThreadSummary threadSummaryA04 = c60u.A03;
                            if (threadSummaryA04 == null) {
                                threadSummaryA04 = A04(threadKey);
                            }
                            if (!((C2PF) C272118f.A01(100108)).A01(fbUserSession, threadSummaryA04)) {
                                Integer num = C1C7.A00;
                                C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68219);
                                if (AbstractC181898hE.A00(context, fbUserSession, threadKey, threadSummaryA04, (C80183nt) AbstractC272018e.A05(66967), c60u, capabilities) && !((C5TU) c29931Lm.get()).A00()) {
                                    c181858hA.A0E = new VideoCallingButtonImplementation(context, fbUserSession, threadKey, c181858hA.A0h, c60u, c181858hA.A0m);
                                    obj = C1Y5.A02;
                                }
                                c181858hA.A0W = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    c181858hA.A0W = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0W != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c7 A[Catch: Exception -> 0x00d3, all -> 0x00d9, TryCatch #2 {Exception -> 0x00d3, blocks: (B:63:0x0015, B:65:0x001d, B:79:0x0052, B:81:0x0073, B:83:0x0077, B:84:0x007b, B:86:0x008a, B:88:0x00ab, B:90:0x00b7, B:92:0x00c9, B:91:0x00c7, B:66:0x0022, B:68:0x0028, B:70:0x002c, B:71:0x0031, B:77:0x004a, B:74:0x0037, B:76:0x0047, B:96:0x00cf, B:97:0x00d2), top: B:113:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0Q(C181858hA c181858hA) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c181858hA.A0X == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.rtc.threadviewbutton.voip.implementation.VoipButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.rtc.plugins.threadviewbutton.voip.RtcThreadviewbuttonVoipKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181868hB.A00;
                        if (i2 != i || (bool = AbstractC181868hB.A01) == null) {
                            if (AbstractC181868hB.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.rtc.threadviewbutton.voip.RtcThreadviewbuttonVoipKillSwitch");
                                try {
                                    try {
                                        AbstractC181868hB.A01 = true;
                                        AbstractC181868hB.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC181868hB.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c181858hA.A0d;
                        ThreadKey threadKey = c181858hA.A0Z;
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(threadKey, 1);
                        C24750yX.A0G(c60u, 2);
                        C24750yX.A0G(capabilities, 3);
                        C24750yX.A0G(fbUserSession, 4);
                        if (c60u == C60U.A0A) {
                            obj = C1Y5.A03;
                            c181858hA.A0X = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            ThreadSummary threadSummaryA04 = c60u.A03;
                            if (threadSummaryA04 == null) {
                                threadSummaryA04 = A04(threadKey);
                            }
                            if (!((C2PF) C272118f.A01(100108)).A01(fbUserSession, threadSummaryA04)) {
                                Integer num = C1C7.A00;
                                C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68219);
                                if (A0A(fbUserSession, threadKey, threadSummaryA04, (C80183nt) AbstractC272018e.A05(66967), c60u, capabilities) && !((C5TU) c29931Lm.get()).A00()) {
                                    c181858hA.A0F = new VoipButtonImplementation(context, c181858hA.A0e, fbUserSession, threadKey, c181858hA.A0h, c60u, c181858hA.A0m);
                                    obj = C1Y5.A02;
                                }
                                c181858hA.A0X = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    c181858hA.A0X = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0X != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0069 A[Catch: Exception -> 0x00d0, all -> 0x00d6, TryCatch #0 {Exception -> 0x00d0, blocks: (B:65:0x0013, B:67:0x001b, B:75:0x0035, B:77:0x0047, B:79:0x0053, B:85:0x0061, B:89:0x006e, B:91:0x0088, B:94:0x0091, B:96:0x0099, B:98:0x009f, B:100:0x00a5, B:102:0x00c0, B:88:0x006b, B:87:0x0069, B:68:0x0020, B:70:0x0026, B:72:0x002a, B:73:0x002f), top: B:116:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0091 A[Catch: Exception -> 0x00d0, all -> 0x00d6, TryCatch #0 {Exception -> 0x00d0, blocks: (B:65:0x0013, B:67:0x001b, B:75:0x0035, B:77:0x0047, B:79:0x0053, B:85:0x0061, B:89:0x006e, B:91:0x0088, B:94:0x0091, B:96:0x0099, B:98:0x009f, B:100:0x00a5, B:102:0x00c0, B:88:0x006b, B:87:0x0069, B:68:0x0020, B:70:0x0026, B:72:0x002a, B:73:0x002f), top: B:116:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0099 A[Catch: Exception -> 0x00d0, all -> 0x00d6, TryCatch #0 {Exception -> 0x00d0, blocks: (B:65:0x0013, B:67:0x001b, B:75:0x0035, B:77:0x0047, B:79:0x0053, B:85:0x0061, B:89:0x006e, B:91:0x0088, B:94:0x0091, B:96:0x0099, B:98:0x009f, B:100:0x00a5, B:102:0x00c0, B:88:0x006b, B:87:0x0069, B:68:0x0020, B:70:0x0026, B:72:0x002a, B:73:0x002f), top: B:116:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0R(C181858hA c181858hA) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        ThreadKey threadKey;
        if (c181858hA.A0Y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181858hA.A0a;
            c1ye.A02("messaging.threadsettings.threadviewentrypoint.implementation.ThreadSettingsButtonImplementation");
            try {
                try {
                    Boolean boolBZU = c181858hA.A0g.BZU("com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.ThreadsettingsThreadviewentrypointKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182008hP.A00 != i || (bool = AbstractC182008hP.A01) == null) ? AbstractC182008hP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C60U c60u = c181858hA.A0b;
                        Capabilities capabilities = c181858hA.A0l;
                        Context context = c181858hA.A0d;
                        FbUserSession fbUserSession = c181858hA.A0f;
                        ThreadSummary threadSummary = c60u.A03;
                        if (capabilities.A00(23)) {
                            C272118f.A01(67757);
                            if (C113005Rn.A00(fbUserSession)) {
                                if (!capabilities.A00(195)) {
                                    if (threadSummary != null) {
                                        if (!threadSummary.A0i.A1I()) {
                                            C41H c41h = (C41H) AbstractC272018e.A05(68085);
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318088836822382L) || !c41h.A01(fbUserSession, threadSummary.A0i)) {
                                                threadKey = threadSummary.A0i;
                                                if (!C5TP.A00(fbUserSession, threadKey, capabilities)) {
                                                    if (!threadKey.A16() && !threadKey.A17()) {
                                                        C1C7.A04(fbUserSession, 68309);
                                                        if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A09, 36325755352799988L)) {
                                                        }
                                                        c181858hA.A0Y = obj;
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                            C0CT.A00(j, -1763805368);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c181858hA.A0G = new ThreadSettingsButtonImplementation(context, fbUserSession, c181858hA.A0Z, c60u, c181858hA.A0i, c181858hA.A0k);
                                    obj = C1Y5.A02;
                                    c181858hA.A0Y = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                }
                                obj = C1Y5.A03;
                                c181858hA.A0Y = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            } else {
                                if (threadSummary != null) {
                                    C41H c41h2 = (C41H) AbstractC272018e.A05(68085);
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318088836822382L)) {
                                        threadKey = threadSummary.A0i;
                                        if (!C5TP.A00(fbUserSession, threadKey, capabilities)) {
                                        }
                                        obj = C1Y5.A03;
                                        c181858hA.A0Y = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                        }
                                    }
                                }
                                c181858hA.A0G = new ThreadSettingsButtonImplementation(context, fbUserSession, c181858hA.A0Z, c60u, c181858hA.A0i, c181858hA.A0k);
                                obj = C1Y5.A02;
                                c181858hA.A0Y = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        } else {
                            obj = C1Y5.A03;
                            c181858hA.A0Y = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c181858hA.A0Y = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181858hA.A0Y != C1Y5.A03;
    }
}
