package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.contentdiscovery.plugins.core.badge.birthday.LifeEventBirthdayBadgeImplementation;
import com.facebook.messaging.sharing.contentdiscovery.plugins.core.badge.checkin.LifeEventCheckInBadgeImplementation;
import com.facebook.messaging.sharing.contentdiscovery.plugins.core.badge.moved.LifeEventMovedBadgeImplementation;
import com.facebook.messaging.sharing.contentdiscovery.plugins.core.badge.work.LifeEventWorkBadgeImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5GO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5GO {
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public LifeEventBirthdayBadgeImplementation A06;
    public LifeEventCheckInBadgeImplementation A07;
    public LifeEventMovedBadgeImplementation A08;
    public LifeEventWorkBadgeImplementation A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public final C4H2 A0K = C1Y9.A02;
    public final C1YE A0L = C1YE.A01;
    public final FbUserSession A0M;

    public C5GO(FbUserSession fbUserSession) {
        this.A0M = fbUserSession;
    }

    public static boolean A00(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        if (c5go.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.fxcal.badges.facebook.FacebookAppBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.fxcal.plugins.badges.FxCallBadgesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156697Wd.A00 != i || (bool = AbstractC156697Wd.A01) == null) ? AbstractC156697Wd.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    c5go.A0A = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c5go.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0A != C1Y5.A03;
    }

    public static boolean A01(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        if (c5go.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.fxcal.badges.instagram.InstagramAppBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.fxcal.plugins.badges.FxCallBadgesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156697Wd.A00 != i || (bool = AbstractC156697Wd.A01) == null) ? AbstractC156697Wd.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    c5go.A0B = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c5go.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0B != C1Y5.A03;
    }

    public static boolean A02(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        if (c5go.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.integrity.threadwarnings.core.badge.ReportedUserBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.integrity.threadwarnings.plugins.core.ReportedUserKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1722682s.A00 != i || (bool = AbstractC1722682s.A01) == null) ? AbstractC1722682s.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    c5go.A0C = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c5go.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0C != C1Y5.A03;
    }

    public static boolean A03(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        if (c5go.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.presence.badge.active.ActiveNowBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.presence.plugins.badge.PresenceBadgeKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C5GP.A00 != i || (bool = C5GP.A01) == null) ? C5GP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c5go.A0D = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c5go.A0D = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c5go.A0D != C1Y5.A03;
    }

    public static boolean A04(C5GO c5go) {
        boolean zBooleanValue;
        Boolean bool;
        if (c5go.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.reels.badge.unseen.UnreadReelsBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.reels.plugins.badge.ReelsBadgeKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC155537Oa.A00;
                        if (i2 != i || (bool = AbstractC155537Oa.A01) == null) {
                            if (AbstractC155537Oa.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.reels.badge.ReelsBadgeKillSwitch");
                                try {
                                    try {
                                        AbstractC155537Oa.A01 = true;
                                        AbstractC155537Oa.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC155537Oa.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    c5go.A0E = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    c5go.A0E = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0E != C1Y5.A03;
    }

    public static boolean A05(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5go.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.sharing.contentdiscovery.core.badge.birthday.LifeEventBirthdayBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.sharing.contentdiscovery.plugins.core.SharingContentdiscoveryCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X5.A00 != i || (bool = C7X5.A01) == null) ? C7X5.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5go.A0M;
                        C24750yX.A0G(fbUserSession, 1);
                        LifeEventBirthdayBadgeImplementation lifeEventBirthdayBadgeImplementation = new LifeEventBirthdayBadgeImplementation();
                        lifeEventBirthdayBadgeImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5go.A06 = lifeEventBirthdayBadgeImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5go.A0F = obj;
                } catch (Exception e) {
                    c5go.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0F != C1Y5.A03;
    }

    public static boolean A06(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5go.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.sharing.contentdiscovery.core.badge.checkin.LifeEventCheckInBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.sharing.contentdiscovery.plugins.core.SharingContentdiscoveryCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X5.A00 != i || (bool = C7X5.A01) == null) ? C7X5.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5go.A0M;
                        C24750yX.A0G(fbUserSession, 1);
                        LifeEventCheckInBadgeImplementation lifeEventCheckInBadgeImplementation = new LifeEventCheckInBadgeImplementation();
                        lifeEventCheckInBadgeImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5go.A07 = lifeEventCheckInBadgeImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5go.A0G = obj;
                } catch (Exception e) {
                    c5go.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0G != C1Y5.A03;
    }

    public static boolean A07(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5go.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.sharing.contentdiscovery.core.badge.moved.LifeEventMovedBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.sharing.contentdiscovery.plugins.core.SharingContentdiscoveryCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X5.A00 != i || (bool = C7X5.A01) == null) ? C7X5.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5go.A0M;
                        C24750yX.A0G(fbUserSession, 1);
                        LifeEventMovedBadgeImplementation lifeEventMovedBadgeImplementation = new LifeEventMovedBadgeImplementation();
                        lifeEventMovedBadgeImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5go.A08 = lifeEventMovedBadgeImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5go.A0H = obj;
                } catch (Exception e) {
                    c5go.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0H != C1Y5.A03;
    }

    public static boolean A08(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5go.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A02("messaging.sharing.contentdiscovery.core.badge.work.LifeEventWorkBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU("com.facebook.messaging.sharing.contentdiscovery.plugins.core.SharingContentdiscoveryCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X5.A00 != i || (bool = C7X5.A01) == null) ? C7X5.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5go.A0M;
                        C24750yX.A0G(fbUserSession, 1);
                        LifeEventWorkBadgeImplementation lifeEventWorkBadgeImplementation = new LifeEventWorkBadgeImplementation();
                        lifeEventWorkBadgeImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5go.A09 = lifeEventWorkBadgeImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5go.A0I = obj;
                } catch (Exception e) {
                    c5go.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0I != C1Y5.A03;
    }

    public static boolean A09(C5GO c5go) {
        boolean zA00;
        Boolean bool;
        if (c5go.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            String strA00 = AbstractC165597oP.A00(93);
            c1ye.A02("messaging.tincan.core.badge.TincanBadgeImplementation");
            try {
                try {
                    Boolean boolBZU = c5go.A0K.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (T92.A00 != i || (bool = T92.A01) == null) ? T92.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    c5go.A0J = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c5go.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5go.A0J != C1Y5.A03;
    }
}
