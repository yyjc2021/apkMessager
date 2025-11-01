package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.events.threadview.EventsThreadViewSubtitle;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadviewsubtitle.sidechatthreadviewsubtitle.SidechatThreadviewSubtitleImplementation;
import com.facebook.messaging.events.model.EventData;
import com.facebook.messaging.events.plugins.threadview.eventssubtitle.EventsSubtitleImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.presence.plugins.core.threadsubtitle.PresenceSubtitleTextKotlin;
import com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.threadsubtitle.DiscoverablePublicBroadcastChatSubtitle;
import com.facebook.messaging.publicchats.plugins.threadview.threadtitle.ThreadSubtitleImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.plugins.thread.threadsubtitle.NotesThreadSubtitle;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8cb */
/* loaded from: classes5.dex */
public final class C179728cb {
    public EventsThreadViewSubtitle A01;
    public SidechatThreadviewSubtitleImplementation A02;
    public EventsSubtitleImplementation A03;
    public PresenceSubtitleTextKotlin A04;
    public DiscoverablePublicBroadcastChatSubtitle A05;
    public ThreadSubtitleImplementation A06;
    public NotesThreadSubtitle A07;
    public int[] A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public final Context A0J;
    public final AbstractC90674Kz A0K;
    public final ThreadSummary A0L;
    public final User A0N;
    public final UserKey A0O;
    public final C33901cz A0P;
    public final FbUserSession A0Q;
    public final Capabilities A0S;
    public final C4H2 A0R = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0M = C1YE.A01;

    public C179728cb(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, User user, UserKey userKey, Capabilities capabilities, C33901cz c33901cz) {
        this.A0J = context;
        this.A0O = userKey;
        this.A0N = user;
        this.A0S = capabilities;
        this.A0L = threadSummary;
        this.A0P = c33901cz;
        this.A0K = abstractC90674Kz;
        this.A0Q = fbUserSession;
    }

    @NeverInline
    public static EventsSubtitleImplementation A00(Context context, ThreadSummary threadSummary, C33901cz c33901cz) {
        C24750yX.A0G(context, 1);
        EventsSubtitleImplementation eventsSubtitleImplementation = new EventsSubtitleImplementation();
        eventsSubtitleImplementation.A00 = context;
        eventsSubtitleImplementation.A03 = threadSummary;
        eventsSubtitleImplementation.A04 = c33901cz;
        eventsSubtitleImplementation.A02 = C273518x.A00(82409);
        eventsSubtitleImplementation.A01 = AbstractC93734aB.A0d();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return eventsSubtitleImplementation;
    }

    @NeverInline
    public static ThreadSubtitleImplementation A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0J(context, fbUserSession);
        ThreadSubtitleImplementation threadSubtitleImplementation = new ThreadSubtitleImplementation();
        threadSubtitleImplementation.A02 = threadSummary;
        threadSubtitleImplementation.A00 = context;
        threadSubtitleImplementation.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSubtitleImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x003f A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:47:0x0013, B:49:0x001b, B:57:0x0035, B:61:0x0042, B:63:0x0048, B:65:0x0059, B:66:0x005b, B:60:0x003f, B:50:0x0020, B:52:0x0026, B:54:0x002a, B:55:0x002f), top: B:80:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        if (c179728cb.A09 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.business.p2bdifferentiation.titlebarsubtitle.P2BIdentityThreadTitleBarSubtitle");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.business.plugins.p2bdifferentiation.BusinessP2bdifferentiationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182488iM.A00 != i || (bool = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        User user = c179728cb.A0N;
                        C24750yX.A0G(c179728cb.A0Q, 1);
                        Object obj = (user == null || !user.A0D() || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323775372874387L)) ? C1Y5.A03 : C1Y5.A02;
                        c179728cb.A09 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A09 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A09 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0045 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:50:0x0013, B:52:0x001b, B:60:0x0035, B:62:0x003a, B:63:0x003c, B:68:0x0048, B:70:0x004c, B:72:0x0054, B:73:0x005f, B:67:0x0045, B:53:0x0020, B:55:0x0026, B:57:0x002a, B:58:0x002f), top: B:87:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        Object obj;
        EventData eventData;
        if (c179728cb.A0A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.communitymessaging.events.threadview.EventsThreadViewSubtitle");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.communitymessaging.plugins.events.CommunitymessagingEventsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C5TA.A00 != i || (bool = C5TA.A01) == null) ? C5TA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = c179728cb.A0L;
                        if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) || threadSummary == null || (eventData = threadSummary.A0Z) == null || Long.valueOf(eventData.A01) == null) {
                            obj = C1Y5.A03;
                        } else {
                            c179728cb.A01 = new EventsThreadViewSubtitle(c179728cb.A0J, threadSummary);
                            obj = C1Y5.A02;
                        }
                        c179728cb.A0A = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0A = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0A != C1Y5.A03;
    }

    public static boolean A04(C179728cb c179728cb) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        ThreadSummary threadSummary;
        if (c179728cb.A0B == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.communitymessaging.threadedreplies.threadviewsubtitle.sidechatthreadviewsubtitle.SidechatThreadviewSubtitleImplementation");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadviewsubtitle.CommunitymessagingThreadedrepliesThreadviewsubtitleKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC179778cg.A00;
                        if (i2 != i || (bool = AbstractC179778cg.A01) == null) {
                            if (AbstractC179778cg.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.threadedreplies.threadviewsubtitle.CommunitymessagingThreadedrepliesThreadviewsubtitleKillSwitch");
                                try {
                                    try {
                                        AbstractC179778cg.A01 = true;
                                        AbstractC179778cg.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC179778cg.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue && (threadSummary = c179728cb.A0L) != null && threadSummary.A0i.A1I()) {
                        c179728cb.A02 = new SidechatThreadviewSubtitleImplementation(threadSummary);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c179728cb.A0B = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c179728cb.A0B = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0047 A[Catch: Exception -> 0x005f, all -> 0x0065, TryCatch #0 {Exception -> 0x005f, blocks: (B:55:0x0013, B:57:0x001b, B:65:0x0035, B:67:0x0039, B:68:0x003b, B:75:0x004a, B:77:0x004e, B:79:0x0054, B:81:0x005a, B:82:0x005c, B:74:0x0047, B:58:0x0020, B:60:0x0026, B:62:0x002a, B:63:0x002f), top: B:96:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        ThreadKey threadKey;
        if (c179728cb.A0C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.copresence.threadheader.threadsubtitle.CopresenceThreadsubtitleImplementation");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.copresence.plugins.threadheader.ThreadheaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136576ak.A00 != i || (bool = AbstractC136576ak.A01) == null) ? AbstractC136576ak.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = c179728cb.A0L;
                        if (ThreadKey.A0q(threadSummary != null ? threadSummary.A0i : null) || (threadSummary != null && (threadKey = threadSummary.A0i) != null && (threadKey.A1L() || threadKey.A1P()))) {
                            obj = C1Y5.A02;
                        }
                        c179728cb.A0C = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    } else {
                        obj = C1Y5.A03;
                        c179728cb.A0C = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0C = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x004e A[Catch: Exception -> 0x0064, all -> 0x006a, TryCatch #1 {Exception -> 0x0064, blocks: (B:45:0x0013, B:47:0x001b, B:55:0x0035, B:60:0x0051, B:62:0x0057, B:63:0x0061, B:59:0x004e, B:48:0x0020, B:50:0x0026, B:52:0x002a, B:53:0x002f), top: B:77:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179728cb.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.events.threadview.eventssubtitle.EventsSubtitleImplementation");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.events.plugins.threadview.EventsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179788ch.A00 != i || (bool = AbstractC179788ch.A01) == null) ? AbstractC179788ch.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = c179728cb.A0L;
                        C33901cz c33901cz = c179728cb.A0P;
                        C24750yX.A0G(c33901cz, 1);
                        List list = (List) c33901cz.A02("eventsSecondaryData", null);
                        if (C2TH.A08(threadSummary) && list != null && AbstractC165607oQ.A1b(list)) {
                            c179728cb.A03 = A00(c179728cb.A0J, threadSummary, c33901cz);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c179728cb.A0D = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0D = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x003f A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:45:0x0013, B:47:0x001b, B:55:0x0035, B:59:0x0042, B:61:0x004a, B:62:0x004c, B:58:0x003f, B:48:0x0020, B:50:0x0026, B:52:0x002a, B:53:0x002f), top: B:76:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        if (c179728cb.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.interop.core.threadviewsubtitle.ActorTypeSubtitleTextKotlin");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.interop.plugins.core.InteropKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182498iN.A00 != i || (bool = AbstractC182498iN.A01) == null) ? AbstractC182498iN.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        UserKey userKey = c179728cb.A0O;
                        Capabilities capabilities = c179728cb.A0S;
                        C24750yX.A0G(capabilities, 1);
                        Object obj = (userKey == null || !capabilities.A00(37)) ? C1Y5.A03 : C1Y5.A02;
                        c179728cb.A0E = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0E != C1Y5.A03;
    }

    public static boolean A08(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179728cb.A0F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.presence.core.threadsubtitle.PresenceSubtitleTextKotlin");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.presence.plugins.core.PresenceCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2PP.A00 != i || (bool = C2PP.A01) == null) ? C2PP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && ((C46M) C272118f.A01(65608)).BZJ()) {
                        c179728cb.A04 = new PresenceSubtitleTextKotlin(c179728cb.A0J, c179728cb.A0Q, c179728cb.A0P);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c179728cb.A0F = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179728cb.A0F = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0049 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:42:0x0013, B:44:0x001b, B:52:0x0035, B:54:0x003d, B:56:0x004b, B:55:0x0049, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:70:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179728cb.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.publicchats.broadcastchats.threadview.threadsubtitle.DiscoverablePublicBroadcastChatSubtitle");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.PublicchatsBroadcastchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179798ci.A00 != i || (bool = AbstractC179798ci.A01) == null) ? AbstractC179798ci.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = c179728cb.A0L;
                        if (C2TH.A07(threadSummary)) {
                            c179728cb.A05 = new DiscoverablePublicBroadcastChatSubtitle(c179728cb.A0J, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c179728cb.A0G = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0034 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0037, B:53:0x003f, B:54:0x004b, B:50:0x0034, B:44:0x0020, B:46:0x0028, B:47:0x002d), top: B:68:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(C179728cb c179728cb) {
        boolean zBooleanValue;
        Object obj;
        if (c179728cb.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("messaging.publicchats.threadview.threadtitle.ThreadSubtitleImplementation");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = c179728cb.A0L;
                        if (C2TH.A08(threadSummary)) {
                            c179728cb.A06 = A01(c179728cb.A0J, c179728cb.A0Q, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c179728cb.A0H = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0035, B:53:0x0049, B:55:0x0057, B:54:0x0055, B:44:0x0020, B:46:0x0026, B:48:0x002a, B:49:0x002f), top: B:69:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0B(C179728cb c179728cb) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179728cb.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179728cb.A0M;
            c1ye.A02("presence.note.thread.threadsubtitle.NotesThreadSubtitle");
            try {
                try {
                    Boolean boolBZU = c179728cb.A0R.BZU("com.facebook.presence.note.plugins.thread.NoteThreadKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179808cj.A00 != i || (bool = AbstractC179808cj.A01) == null) ? AbstractC179808cj.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c179728cb.A0Q;
                        Context context = c179728cb.A0J;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68418);
                        if (C35791gc.A04(fbUserSession)) {
                            c179728cb.A07 = new NotesThreadSubtitle(context, c179728cb.A0P);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c179728cb.A0I = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179728cb.A0I = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179728cb.A0I != C1Y5.A03;
    }
}
