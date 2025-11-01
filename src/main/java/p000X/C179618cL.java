package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.plugins.interfaceextensions.sendercontext.transition.SenderContextTransition;
import com.facebook.messaging.threadview.plugins.readstatus.transition.MessageReadStateTransition;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8cL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179618cL {
    public SenderContextTransition A00;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final FbUserSession A08;
    public final C2QM A09;
    public final boolean A0B;
    public final C4H2 A0C = C1Y9.A02;
    public int A01 = -1;
    public final C1YE A0A = C1YE.A01;

    public C179618cL(FbUserSession fbUserSession, C2QM c2qm, boolean z) {
        this.A08 = fbUserSession;
        this.A09 = c2qm;
        this.A0B = z;
    }

    public static int A00(C179618cL c179618cL) {
        int i = c179618cL.A01;
        if (i == -1) {
            i = A02(c179618cL) ? 1 : 0;
            if (A04(c179618cL)) {
                i++;
            }
            if (A03(c179618cL)) {
                i++;
            }
            if (A06(c179618cL)) {
                i++;
            }
            if (A05(c179618cL)) {
                i++;
            }
            if (A01(c179618cL)) {
                i++;
            }
            c179618cL.A01 = i;
        }
        return i;
    }

    public static boolean A01(C179618cL c179618cL) {
        boolean zBooleanValue;
        if (c179618cL.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179618cL.A0A;
            c1ye.A02("messaging.reactions.reactions.messagenux.transition.NuxTransition");
            try {
                try {
                    Boolean boolBZU = c179618cL.A0C.BZU("com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i);
                    }
                    c179618cL.A02 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179618cL.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179618cL.A02 != C1Y5.A03;
    }

    public static boolean A02(C179618cL c179618cL) {
        boolean zA00;
        Boolean bool;
        if (c179618cL.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179618cL.A0A;
            c1ye.A02("messaging.threadview.defaults.tileanddeliverystatus.transition.SenderTileTransition");
            try {
                try {
                    Boolean boolBZU = c179618cL.A0C.BZU("com.facebook.messaging.threadview.plugins.defaults.ThreadviewDefaultsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8ZS.A00 != i || (bool = C8ZS.A01) == null) ? C8ZS.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(c179618cL.A08, 0);
                        C272118f.A01(67706);
                    }
                    c179618cL.A03 = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179618cL.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179618cL.A03 != C1Y5.A03;
    }

    public static boolean A03(C179618cL c179618cL) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179618cL.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179618cL.A0A;
            c1ye.A02("messaging.threadview.interfaceextensions.sendercontext.transition.SenderContextTransition");
            try {
                try {
                    Boolean boolBZU = c179618cL.A0C.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c179618cL.A00 = new SenderContextTransition();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c179618cL.A04 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179618cL.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179618cL.A04 != C1Y5.A03;
    }

    public static boolean A04(C179618cL c179618cL) {
        boolean zA00;
        Boolean bool;
        if (c179618cL.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179618cL.A0A;
            c1ye.A02("messaging.threadview.messagedetails.transition.MessageDetailsTransition");
            try {
                try {
                    Boolean boolBZU = c179618cL.A0C.BZU("com.facebook.messaging.threadview.plugins.messagedetails.ThreadviewMessagedetailsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178658aa.A00 != i || (bool = AbstractC178658aa.A01) == null) ? AbstractC178658aa.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c179618cL.A05 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179618cL.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179618cL.A05 != C1Y5.A03;
    }

    public static boolean A05(C179618cL c179618cL) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179618cL.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179618cL.A0A;
            c1ye.A02("messaging.threadview.readstatus.transition.MessageReadStateTransition");
            try {
                try {
                    Boolean boolBZU = c179618cL.A0C.BZU("com.facebook.messaging.threadview.plugins.readstatus.ThreadviewReadstatusKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC177988Ye.A00 != i || (bool = AbstractC177988Ye.A01) == null) ? AbstractC177988Ye.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c179618cL.A08;
                        C2U0 c2u0 = MessageReadStateTransition.A00;
                        C24750yX.A0G(fbUserSession, 0);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c179618cL.A06 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179618cL.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179618cL.A06 != C1Y5.A03;
    }

    public static boolean A06(C179618cL c179618cL) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c179618cL.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c179618cL.A0A;
            c1ye.A02("messaging.threadview.sendstatus.transition.MessageSendStateTransition");
            try {
                try {
                    Boolean boolBZU = c179618cL.A0C.BZU("com.facebook.messaging.threadview.plugins.sendstatus.ThreadviewSendstatusKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC52412Tz.A00 != i || (bool = AbstractC52412Tz.A01) == null) ? AbstractC52412Tz.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(c179618cL.A08, 0);
                        C272118f.A01(67706);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c179618cL.A07 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c179618cL.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c179618cL.A07 != C1Y5.A03;
    }
}
