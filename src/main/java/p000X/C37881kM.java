package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.plugins.autologin.inboxlifecycle.SSOAutoLoginInboxLifecycleImplementation;
import com.facebook.messaging.bugreporter.plugins.inbox.lifecycle.InboxLifecycleImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.markfolderseen.InboxMarkFolderSeenImplementation;
import com.facebook.messaging.integrity.frx.proactivewarning.plugins.appstartup.inboxlifecycle.InboxLifecycleProactiveWarningExposureLogging;
import com.facebook.messaging.integrity.threadlimits.plugins.core.inboxlifecyclesuspense.ThreadLimitsInboxLifecycleSuspenseListenerImplementation;
import com.facebook.messaging.msys.errorhandler.plugins.errorhandler.fragmenterrorhandler.FragmentErrorHandlerImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation;
import com.facebook.messaging.neue.nux.plugins.survey.inboxlifecycle.InboxLifecycleEndOfNuxSurveyImplementation;
import com.facebook.messaging.notify.permissions.plugins.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation;
import com.facebook.messaging.notify.plugins.inbox.inboxlifecycle.InboxLifecycleClearNotificationImplementation;
import com.facebook.messaging.periodicdeprecation.plugins.inboxlifecycle.periodicdeprecation.PeriodicDeprecationImplementation;
import com.facebook.messaging.prefetcher.plugins.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher;
import com.facebook.messaging.presence.plugins.inboxperf.inboxlifecyclelistener.InboxLifecyclePerfLoggingImplementation;
import com.facebook.messaging.rtc.meetups.speakeasy.plugins.logging.inboxlifecycle.InboxLifecycleLoggingImplementation;
import com.facebook.messaging.threadwarning.plugins.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.featurelimit.inboxlifecyclesuspense.FeatureLimitsInboxLifecycleSuspenseListener;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1kM */
/* loaded from: classes2.dex */
public final class C37881kM {
    public SSOAutoLoginInboxLifecycleImplementation A00;
    public InboxLifecycleImplementation A01;
    public com.facebook.messaging.chatheads.plugins.core.inboxlifecycle.InboxLifecycleImplementation A02;
    public InboxMarkFolderSeenImplementation A03;
    public InboxLifecycleProactiveWarningExposureLogging A04;
    public ThreadLimitsInboxLifecycleSuspenseListenerImplementation A05;
    public FragmentErrorHandlerImplementation A06;
    public InboxFilterStatusBroadcastListenerImplementation A07;
    public InboxLifecycleEndOfNuxSurveyImplementation A08;
    public InboxLifecycleNotificationsPermissionImplementation A09;
    public InboxLifecycleClearNotificationImplementation A0A;
    public PeriodicDeprecationImplementation A0B;
    public InboxLifecycleMessagesPrefetcher A0C;
    public InboxLifecyclePerfLoggingImplementation A0D;
    public InboxLifecycleLoggingImplementation A0E;
    public ThreadWarningInboxLifecycleImplementation A0F;
    public FeatureLimitsInboxLifecycleSuspenseListener A0G;
    public Object A0H;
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
    public final Context A0Y;
    public final LifecycleOwner A0Z;
    public final FbUserSession A0a;
    public final C4H2 A0b = C1Y9.A02;
    public final C1YE A0c = C1YE.A01;
    public final Fragment A0d;
    public final C0X0 A0e;
    public final AbstractC90674Kz A0f;
    public final C4B2 A0g;

    public C37881kM(Context context, Fragment fragment, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C4B2 c4b2) {
        this.A0Y = context;
        this.A0f = abstractC90674Kz;
        this.A0e = c0x0;
        this.A0Z = lifecycleOwner;
        this.A0g = c4b2;
        this.A0a = fbUserSession;
        this.A0d = fragment;
    }

    public static InboxFilterStatusBroadcastListenerImplementation A00(Context context, FbUserSession fbUserSession, C4B2 c4b2) {
        C18Q.A0W(context, c4b2, fbUserSession);
        InboxFilterStatusBroadcastListenerImplementation inboxFilterStatusBroadcastListenerImplementation = new InboxFilterStatusBroadcastListenerImplementation();
        inboxFilterStatusBroadcastListenerImplementation.A00 = context;
        inboxFilterStatusBroadcastListenerImplementation.A03 = c4b2;
        inboxFilterStatusBroadcastListenerImplementation.A01 = fbUserSession;
        inboxFilterStatusBroadcastListenerImplementation.A02 = AbstractC29061Hl.A02(fbUserSession, 69567);
        inboxFilterStatusBroadcastListenerImplementation.A04 = AnonymousClass016.A01(new C188458uW(inboxFilterStatusBroadcastListenerImplementation, 45));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inboxFilterStatusBroadcastListenerImplementation;
    }

    public static boolean A01(C37881kM c37881kM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37881kM.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.accountlogin.autologin.inboxlifecycle.SSOAutoLoginInboxLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.accountlogin.plugins.autologin.AccountloginAutologinKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC37921kQ.A00;
                        if (i2 != i || (bool = AbstractC37921kQ.A01) == null) {
                            if (AbstractC37921kQ.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.accountlogin.autologin.AccountloginAutologinKillSwitch");
                                try {
                                    try {
                                        AbstractC37921kQ.A01 = true;
                                        AbstractC37921kQ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC37921kQ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c37881kM.A00 = new SSOAutoLoginInboxLifecycleImplementation(c37881kM.A0Y, c37881kM.A0e, c37881kM.A0a);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0Q = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c37881kM.A0Q = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0Q != C1Y5.A03;
    }

    public static boolean A02(C37881kM c37881kM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c37881kM.A0R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.inbox.fragment.core.markfolderseen.InboxMarkFolderSeenImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.inbox.fragment.plugins.core.InboxFragmentCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC39571o0.A00 != i || (bool = AbstractC39571o0.A01) == null) ? AbstractC39571o0.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c37881kM.A03 = new InboxMarkFolderSeenImplementation(c37881kM.A0a, c37881kM.A0Y);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0R = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c37881kM.A0R = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0R != C1Y5.A03;
    }

    public static boolean A03(C37881kM c37881kM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c37881kM.A0S == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.nativepagereply.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC36681iA.A00 != i || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c37881kM.A07 = A00(c37881kM.A0Y, c37881kM.A0a, c37881kM.A0g);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0S = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c37881kM.A0S = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0077 A[Catch: Exception -> 0x0083, all -> 0x0089, TryCatch #2 {Exception -> 0x0083, blocks: (B:54:0x0013, B:56:0x001b, B:70:0x0050, B:72:0x0067, B:74:0x0079, B:73:0x0077, B:57:0x0020, B:59:0x0026, B:61:0x002a, B:62:0x002f, B:68:0x0048, B:65:0x0035, B:67:0x0045, B:78:0x007f, B:79:0x0082), top: B:95:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C37881kM c37881kM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37881kM.A0T == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.notify.permissions.inbox.inboxlifecycle.InboxLifecycleNotificationsPermissionImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.notify.permissions.plugins.inbox.NotifyPermissionsInboxKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC119745ki.A00;
                        if (i2 != i || (bool = AbstractC119745ki.A01) == null) {
                            if (AbstractC119745ki.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.notify.permissions.inbox.NotifyPermissionsInboxKillSwitch");
                                try {
                                    try {
                                        AbstractC119745ki.A01 = true;
                                        AbstractC119745ki.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC119745ki.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c37881kM.A0a;
                        C24750yX.A0G(fbUserSession, 0);
                        if (((InterfaceC879447u) C272118f.A01(66066)).BAO() == C0RG.A0j) {
                            c37881kM.A09 = new InboxLifecycleNotificationsPermissionImplementation(c37881kM.A0Y, c37881kM.A0d, c37881kM.A0e, fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c37881kM.A0T = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c37881kM.A0T = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0T != C1Y5.A03;
    }

    public static boolean A05(C37881kM c37881kM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37881kM.A0U == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.notify.inbox.inboxlifecycle.InboxLifecycleClearNotificationImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.notify.plugins.inbox.NotifyInboxKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C21X.A00;
                        if (i2 != i || (bool = C21X.A01) == null) {
                            if (C21X.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.notify.inbox.NotifyInboxKillSwitch");
                                try {
                                    try {
                                        C21X.A01 = true;
                                        C21X.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C21X.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c37881kM.A0A = new InboxLifecycleClearNotificationImplementation(c37881kM.A0a, c37881kM.A0Y);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0U = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c37881kM.A0U = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0U != C1Y5.A03;
    }

    public static boolean A06(C37881kM c37881kM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c37881kM.A0V == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.prefetcher.plugins.messagesprefetcher.PrefetcherMessagesprefetcherKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C21M.A00;
                        if (i2 != i || (bool = C21M.A01) == null) {
                            if (C21M.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.prefetcher.messagesprefetcher.PrefetcherMessagesprefetcherKillSwitch");
                                try {
                                    try {
                                        C21M.A01 = true;
                                        C21M.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C21M.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c37881kM.A0C = new InboxLifecycleMessagesPrefetcher(c37881kM.A0a, c37881kM.A0Y);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0V = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c37881kM.A0V = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0V != C1Y5.A03;
    }

    public static boolean A07(C37881kM c37881kM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c37881kM.A0W == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.presence.inboxperf.inboxlifecyclelistener.InboxLifecyclePerfLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.presence.plugins.inboxperf.PresenceInboxperfKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C21E.A00 != i || (bool = C21E.A01) == null) ? C21E.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c37881kM.A0D = new InboxLifecyclePerfLoggingImplementation(c37881kM.A0a, c37881kM.A0Y);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0W = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c37881kM.A0W = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0W != C1Y5.A03;
    }

    public static boolean A08(C37881kM c37881kM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c37881kM.A0X == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37881kM.A0c;
            c1ye.A02("messaging.threadwarning.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.threadwarning.plugins.core.ThreadwarningCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC461621c.A00 != i || (bool = AbstractC461621c.A01) == null) ? AbstractC461621c.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c37881kM.A0F = new ThreadWarningInboxLifecycleImplementation(c37881kM.A0Y, c37881kM.A0e, c37881kM.A0a);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37881kM.A0X = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c37881kM.A0X = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37881kM.A0X != C1Y5.A03;
    }
}
