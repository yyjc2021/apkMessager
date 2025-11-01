package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.plugins.core.aicquickpromotion.AICharactersThreadViewQPTriggerContextAttributes;
import com.facebook.messaging.aibot.plugins.core.quickpromotion.AISummoningThreadViewQPTriggerContextAttributes;
import com.facebook.messaging.friending.plugins.friending.attributes.ThreadViewFriendingQpTriggerContextAttributes;
import com.facebook.messaging.friending.plugins.smallgroupfriending.attributes.ThreadViewSmallGroupFriendingQpTriggerContextAttributes;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.quickpromotion.attributes.ThreadViewPublicChatsQpTriggerContextAttributes;
import com.facebook.messaging.threadlist.pin.plugins.quickpromotion.attributes.ThreadViewPinnableQpTriggerContextAttribute;
import com.facebook.messaging.threadview.plugins.quickpromotion.attributes.ThreadViewCoreQpTriggerContextAttributes;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.7zY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171557zY {
    public AICharactersThreadViewQPTriggerContextAttributes A00;
    public AISummoningThreadViewQPTriggerContextAttributes A01;
    public ThreadViewFriendingQpTriggerContextAttributes A02;
    public ThreadViewPublicChatsQpTriggerContextAttributes A03;
    public ThreadViewPinnableQpTriggerContextAttribute A04;
    public ThreadViewCoreQpTriggerContextAttributes A05;
    public ThreadViewSmallGroupFriendingQpTriggerContextAttributes A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public final Context A0G;
    public final FbUserSession A0H;
    public final ThreadSummary A0J;
    public final C4H2 A0I = C1Y9.A02;
    public int A06 = -1;
    public final C1YE A0F = C1YE.A01;

    public C171557zY(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        this.A0H = fbUserSession;
        this.A0G = context;
        this.A0J = threadSummary;
    }

    public static int A00(C171557zY c171557zY) {
        int i = c171557zY.A06;
        if (i == -1) {
            i = A08(c171557zY) ? 1 : 0;
            if (A06(c171557zY)) {
                i++;
            }
            if (A03(c171557zY)) {
                i++;
            }
            if (A04(c171557zY)) {
                i++;
            }
            if (A07(c171557zY)) {
                i++;
            }
            if (A05(c171557zY)) {
                i++;
            }
            if (A02(c171557zY)) {
                i++;
            }
            c171557zY.A06 = i;
        }
        return i;
    }

    public static ThreadViewFriendingQpTriggerContextAttributes A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 2);
        ThreadViewFriendingQpTriggerContextAttributes threadViewFriendingQpTriggerContextAttributes = new ThreadViewFriendingQpTriggerContextAttributes();
        threadViewFriendingQpTriggerContextAttributes.A02 = threadSummary;
        threadViewFriendingQpTriggerContextAttributes.A00 = context;
        threadViewFriendingQpTriggerContextAttributes.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadViewFriendingQpTriggerContextAttributes;
    }

    public static boolean A02(C171557zY c171557zY) {
        boolean zBooleanValue;
        Object obj;
        if (c171557zY.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.aibot.core.aicquickpromotion.AICharactersThreadViewQPTriggerContextAttributes");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5TB.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c171557zY.A00 = new AICharactersThreadViewQPTriggerContextAttributes(c171557zY.A0J);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c171557zY.A08 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c171557zY.A08 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c171557zY.A08 != C1Y5.A03;
    }

    public static boolean A03(C171557zY c171557zY) {
        boolean zBooleanValue;
        Object obj;
        if (c171557zY.A09 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.aibot.core.quickpromotion.AISummoningThreadViewQPTriggerContextAttributes");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5TB.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c171557zY.A01 = new AISummoningThreadViewQPTriggerContextAttributes(c171557zY.A0H, c171557zY.A0J);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c171557zY.A09 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c171557zY.A09 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c171557zY.A09 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad A[Catch: Exception -> 0x00e8, all -> 0x00ee, TryCatch #1 {Exception -> 0x00e8, blocks: (B:5:0x0013, B:7:0x001b, B:25:0x0087, B:29:0x0097, B:31:0x009b, B:32:0x009d, B:35:0x00a3, B:37:0x00a7, B:38:0x00a9, B:42:0x00b2, B:45:0x00c7, B:47:0x00d6, B:41:0x00af, B:54:0x00e7, B:40:0x00ad, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:23:0x007f, B:16:0x0035, B:22:0x007c, B:53:0x00e4), top: B:69:0x0013, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2 A[Catch: Exception -> 0x00e8, all -> 0x00ee, TryCatch #1 {Exception -> 0x00e8, blocks: (B:5:0x0013, B:7:0x001b, B:25:0x0087, B:29:0x0097, B:31:0x009b, B:32:0x009d, B:35:0x00a3, B:37:0x00a7, B:38:0x00a9, B:42:0x00b2, B:45:0x00c7, B:47:0x00d6, B:41:0x00af, B:54:0x00e7, B:40:0x00ad, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:23:0x007f, B:16:0x0035, B:22:0x007c, B:53:0x00e4), top: B:69:0x0013, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C171557zY c171557zY) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        if (c171557zY.A0A == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.friending.friending.attributes.ThreadViewFriendingQpTriggerContextAttributes");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.friending.plugins.friending.FriendingQPKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC171587zd.A00;
                        if (i2 != i || (bool = AbstractC171587zd.A01) == null) {
                            if (AbstractC171587zd.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.friending.friending.FriendingQPKillSwitch");
                                try {
                                    try {
                                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                        C24750yX.A0C(contextA00);
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                        FbUserSession fbUserSession = C19p.A07;
                                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                        C272118f.A01(67947);
                                        C24750yX.A0G(fbUserSessionA06, 0);
                                        AbstractC171587zd.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321198392493430L));
                                        AbstractC171587zd.A00 = i;
                                        c1ye.A01();
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    c1ye.A01();
                                    throw th;
                                }
                            }
                            zBooleanValue = AbstractC171587zd.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c171557zY.A0G;
                        ThreadSummary threadSummary = c171557zY.A0J;
                        FbUserSession fbUserSession2 = c171557zY.A0H;
                        C24750yX.A0G(fbUserSession2, 2);
                        C2M9 c2m9 = null;
                        if (((threadSummary == null || (threadKey2 = threadSummary.A0i) == null) ? null : threadKey2.A06) == C2M9.A0M) {
                            if (!C18N.A1X(C1CO.A08(), 36321198392493430L)) {
                                try {
                                    C272118f.A01(66948);
                                    if (!C18N.A1X(C1CO.A03(), 72341706124631558L)) {
                                        obj = C1Y5.A03;
                                    }
                                    c171557zY.A0A = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, -1763805368);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            c171557zY.A02 = A01(context, fbUserSession2, threadSummary);
                            obj = C1Y5.A02;
                            c171557zY.A0A = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else {
                            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                                c2m9 = threadKey.A06;
                            }
                            if (c2m9 != C2M9.A02) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    c171557zY.A0A = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th3) {
                C18P.A17(c1ye);
                throw th3;
            }
        }
        return c171557zY.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[Catch: Exception -> 0x008c, all -> 0x0092, TryCatch #1 {Exception -> 0x008c, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x006e, B:25:0x0074, B:27:0x0082, B:26:0x0080, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:31:0x0088, B:32:0x008b), top: B:46:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C171557zY c171557zY) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c171557zY.A0B == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.friending.smallgroupfriending.attributes.ThreadViewSmallGroupFriendingQpTriggerContextAttributes");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.friending.plugins.smallgroupfriending.FriendingSmallgroupfriendingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC171617zg.A00;
                        if (i2 != i || (bool = AbstractC171617zg.A01) == null) {
                            if (AbstractC171617zg.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.friending.smallgroupfriending.FriendingSmallgroupfriendingKillSwitch");
                                try {
                                    try {
                                        AbstractC171617zg.A01 = true;
                                        AbstractC171617zg.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC171617zg.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = c171557zY.A0J;
                        FbUserSession fbUserSession = c171557zY.A0H;
                        C24750yX.A0G(fbUserSession, 1);
                        C272118f.A01(66947);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323148307714006L) && AbstractC171517zU.A02(fbUserSession, threadSummary)) {
                            c171557zY.A07 = new ThreadViewSmallGroupFriendingQpTriggerContextAttributes(c171557zY.A0G, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c171557zY.A0B = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c171557zY.A0B = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c171557zY.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x0058, B:25:0x0064, B:24:0x0062, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:29:0x006a, B:30:0x006d), top: B:44:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C171557zY c171557zY) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c171557zY.A0C == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.publicchats.quickpromotion.attributes.ThreadViewPublicChatsQpTriggerContextAttributes");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.publicchats.plugins.quickpromotion.PublicchatsQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC171577zb.A00;
                        if (i2 != i || (bool = AbstractC171577zb.A01) == null) {
                            if (AbstractC171577zb.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.publicchats.quickpromotion.PublicchatsQuickpromotionKillSwitch");
                                try {
                                    try {
                                        AbstractC171577zb.A01 = true;
                                        AbstractC171577zb.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC171577zb.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = c171557zY.A0J;
                        if (C2TH.A04(threadSummary)) {
                            c171557zY.A03 = new ThreadViewPublicChatsQpTriggerContextAttributes(threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c171557zY.A0C = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c171557zY.A0C = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c171557zY.A0C != C1Y5.A03;
    }

    public static boolean A07(C171557zY c171557zY) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c171557zY.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.threadlist.pin.quickpromotion.attributes.ThreadViewPinnableQpTriggerContextAttribute");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.threadlist.pin.plugins.quickpromotion.ThreadlistPinQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC171607zf.A00;
                        if (i2 != i || (bool = AbstractC171607zf.A01) == null) {
                            if (AbstractC171607zf.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadlist.pin.quickpromotion.ThreadlistPinQuickpromotionKillSwitch");
                                try {
                                    try {
                                        AbstractC171607zf.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320193371127874L));
                                        AbstractC171607zf.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC171607zf.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue && C18N.A1X(C1CO.A0A(c171557zY.A0H), 36320193371193411L)) {
                        c171557zY.A04 = new ThreadViewPinnableQpTriggerContextAttribute(c171557zY.A0J);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c171557zY.A0D = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c171557zY.A0D = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c171557zY.A0D != C1Y5.A03;
    }

    public static boolean A08(C171557zY c171557zY) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c171557zY.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c171557zY.A0F;
            c1ye.A02("messaging.threadview.quickpromotion.attributes.ThreadViewCoreQpTriggerContextAttributes");
            try {
                try {
                    Boolean boolBZU = c171557zY.A0I.BZU("com.facebook.messaging.threadview.plugins.quickpromotion.ThreadviewQuickpromotionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC171567zZ.A00 != i || (bool = AbstractC171567zZ.A01) == null) ? AbstractC171567zZ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c171557zY.A05 = new ThreadViewCoreQpTriggerContextAttributes(c171557zY.A0G, c171557zY.A0J);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c171557zY.A0E = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c171557zY.A0E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c171557zY.A0E != C1Y5.A03;
    }
}
