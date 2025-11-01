package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl;
import com.facebook.messaging.communitymessaging.plugins.threadview.communitychattitlebarsubtitle.CommunityChatTitleBarSubtitleImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.threadsubtitle.TasLabelSubtitleComponent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8ce */
/* loaded from: classes5.dex */
public final class C179758ce {
    public BusinessChatTitleBarSubtitleComponentImpl A01;
    public CommunityChatTitleBarSubtitleImplementation A02;
    public TasLabelSubtitleComponent A03;
    public int[] A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Context A09;
    public final FbUserSession A0A;
    public final AbstractC90674Kz A0C;
    public final ThreadSummary A0D;
    public final User A0E;
    public final UserKey A0F;
    public final Capabilities A0G;
    public final C33901cz A0H;
    public final C4H2 A0B = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A08 = C1YE.A01;

    public C179758ce(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadSummary threadSummary, User user, UserKey userKey, Capabilities capabilities, C33901cz c33901cz) {
        this.A09 = context;
        this.A0F = userKey;
        this.A0E = user;
        this.A0G = capabilities;
        this.A0D = threadSummary;
        this.A0H = c33901cz;
        this.A0A = fbUserSession;
        this.A0C = abstractC90674Kz;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0061 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:46:0x0013, B:48:0x001b, B:56:0x0035, B:58:0x003e, B:60:0x0044, B:62:0x0055, B:64:0x0063, B:63:0x0061, B:49:0x0020, B:51:0x0026, B:53:0x002a, B:54:0x002f), top: B:78:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C179758ce c179758ce) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179758ce.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179758ce.A08;
            c1ye.A02("messaging.business.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl");
            try {
                try {
                    Boolean boolBZU = c179758ce.A0B.BZU("com.facebook.messaging.business.plugins.p2bdifferentiation.BusinessP2bdifferentiationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182488iM.A00 != i || (bool = AbstractC182488iM.A01) == null) ? AbstractC182488iM.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        User user = c179758ce.A0E;
                        FbUserSession fbUserSession = c179758ce.A0A;
                        C24750yX.A0G(fbUserSession, 1);
                        if (user != null && user.A0D() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323775372874387L)) {
                            c179758ce.A01 = new BusinessChatTitleBarSubtitleComponentImpl(fbUserSession, c179758ce.A0D, user);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c179758ce.A05 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179758ce.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179758ce.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0036 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:46:0x0013, B:48:0x001b, B:58:0x0039, B:60:0x003d, B:61:0x003f, B:63:0x0045, B:64:0x0056, B:57:0x0036, B:49:0x0020, B:51:0x0026, B:53:0x002a, B:54:0x002f), top: B:79:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C179758ce c179758ce) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        if (c179758ce.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179758ce.A08;
            c1ye.A02("messaging.communitymessaging.threadview.communitychattitlebarsubtitle.CommunityChatTitleBarSubtitleImplementation");
            try {
                try {
                    Boolean boolBZU = c179758ce.A0B.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = c179758ce.A0D;
                        if (ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
                            c179758ce.A02 = new CommunityChatTitleBarSubtitleImplementation(c179758ce.A09, c179758ce.A0A, c179758ce.A0C, threadSummary, c179758ce.A0H);
                            obj = C1Y5.A02;
                        }
                        c179758ce.A06 = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                        }
                    } else {
                        obj = C1Y5.A03;
                        c179758ce.A06 = obj;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c179758ce.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179758ce.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0064 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:44:0x0013, B:46:0x001b, B:54:0x0035, B:56:0x0044, B:58:0x0058, B:60:0x0066, B:59:0x0064, B:47:0x0020, B:49:0x0026, B:51:0x002a, B:52:0x002f), top: B:74:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C179758ce c179758ce) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179758ce.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179758ce.A08;
            c1ye.A02("messaging.nativepagereply.biimthreadactionsystem.threadsubtitle.TasLabelSubtitleComponent");
            try {
                try {
                    Boolean boolBZU = c179758ce.A0B.BZU("com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.ThreadActionSystemKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass283.A00 != i || (bool = AnonymousClass283.A01) == null) ? AnonymousClass283.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadSummary threadSummary = c179758ce.A0D;
                        FbUserSession fbUserSession = c179758ce.A0A;
                        Context context = c179758ce.A09;
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(context, 2);
                        if (threadSummary != null) {
                            C41H c41h = (C41H) AbstractC272018e.A05(68085);
                            ThreadKey threadKey = threadSummary.A0i;
                            C24750yX.A0C(threadKey);
                            if (c41h.A01(fbUserSession, threadKey)) {
                                c179758ce.A03 = new TasLabelSubtitleComponent(context, fbUserSession, c179758ce.A0H);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c179758ce.A07 = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c179758ce.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179758ce.A07 != C1Y5.A03;
    }
}
