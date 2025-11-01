package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8gC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181378gC {
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final FbUserSession A0A;
    public final C4H2 A0B = C1Y9.A02;
    public final C1YE A09 = C1YE.A01;

    public C181378gC(FbUserSession fbUserSession) {
        this.A0A = fbUserSession;
    }

    public static boolean A00(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        if (c181378gC.A00 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.editmessage.editmessage.rowitemgrouping.EditedMessageGroupingImplementation");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.editmessage.plugins.editmessage.EditmessageEditmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8YR.A00 != i || (bool = C8YR.A01) == null) ? C8YR.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c181378gC.A00 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A00 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A00 != C1Y5.A03;
    }

    public static boolean A01(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        if (c181378gC.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.powerups.fire.rowitemgrouping.FireMessageRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.powerups.plugins.fire.PowerupsFireKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181558gX.A00 != i || (bool = AbstractC181558gX.A01) == null) ? AbstractC181558gX.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c181378gC.A01 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A01 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A01 != C1Y5.A03;
    }

    public static boolean A02(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        if (c181378gC.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.powerups.giftbox.rowitemgrouping.GiftBoxRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.powerups.plugins.giftbox.PowerupsGiftboxKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136236a5.A00 != i || (bool = AbstractC136236a5.A01) == null) ? AbstractC136236a5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c181378gC.A02 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A02 != C1Y5.A03;
    }

    public static boolean A03(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        if (c181378gC.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.powerups.hearts.rowitemgrouping.HeartsMessageRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.powerups.plugins.hearts.HeartsPowerupKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136266a8.A00 != i || (bool = AbstractC136266a8.A01) == null) ? AbstractC136266a8.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c181378gC.A03 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A03 != C1Y5.A03;
    }

    public static boolean A04(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        if (c181378gC.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.powerupsavatar.common.rowitemgrouping.AvatarPowerUpRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.powerupsavatar.plugins.common.CommonAvatarPowerUpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6X5.A00 != i || (bool = C6X5.A01) == null) ? C6X5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c181378gC.A04 = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A04 != C1Y5.A03;
    }

    public static boolean A05(C181378gC c181378gC) {
        boolean zBooleanValue;
        if (c181378gC.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.reactions.reactions.rowitemgrouping.ReactionsRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i);
                    }
                    c181378gC.A05 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A05 != C1Y5.A03;
    }

    public static boolean A06(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181378gC.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.threadview.message.detail.core.rowitemgrouping.DetailRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.threadview.message.detail.plugins.core.ThreadviewMessageDetailCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183608kW.A00 != i || (bool = AbstractC183608kW.A01) == null) ? AbstractC183608kW.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(c181378gC.A0A, 0);
                        C272118f.A01(67706);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c181378gC.A06 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A06 != C1Y5.A03;
    }

    public static boolean A07(C181378gC c181378gC) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181378gC.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.threadview.sendstatus.rowitemgrouping.SendStatusRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.threadview.plugins.sendstatus.ThreadviewSendstatusKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC52412Tz.A00 != i || (bool = AbstractC52412Tz.A01) == null) ? AbstractC52412Tz.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(c181378gC.A0A, 0);
                        C272118f.A01(67706);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c181378gC.A07 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c181378gC.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A07 != C1Y5.A03;
    }

    public static boolean A08(C181378gC c181378gC) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c181378gC.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181378gC.A09;
            c1ye.A02("messaging.threadview.seenheads.core.rowitemgrouping.SeenHeadsRowItemGrouping");
            try {
                try {
                    Boolean boolBZU = c181378gC.A0B.BZU("com.facebook.messaging.threadview.seenheads.plugins.core.ThreadviewSeenheadsCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C8YQ.A00;
                        if (i2 != i || (bool = C8YQ.A01) == null) {
                            if (C8YQ.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.seenheads.core.ThreadviewSeenheadsCoreKillSwitch");
                                try {
                                    try {
                                        C8YQ.A01 = true;
                                        C8YQ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C8YQ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C24750yX.A0G(c181378gC.A0A, 0);
                        C272118f.A01(67706);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c181378gC.A08 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c181378gC.A08 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181378gC.A08 != C1Y5.A03;
    }
}
