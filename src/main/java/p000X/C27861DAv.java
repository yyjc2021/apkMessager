package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.custombadgetextmetadataprovider.CustomBadgeTextMetadataProviderImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DAv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27861DAv {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CustomBadgeTextMetadataProviderImplementation A04;
    public C1YE A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(C27861DAv c27861DAv) {
        int i = c27861DAv.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06(c27861DAv) ? 1 : 0);
            int i3 = A1N;
            if (A01(c27861DAv)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A05(c27861DAv)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A03(c27861DAv)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A02(c27861DAv)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A04(c27861DAv)) {
                i7 = i6 + 1;
            }
            c27861DAv.A00 = i7;
            i2 = i7;
        }
        return i2;
    }

    public static boolean A01(C27861DAv c27861DAv) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27861DAv.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27861DAv.A05;
            c1ye.A02("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.activeaudiochannelmetadataprovider.ActiveAudioChannelMetadataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27861DAv.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.CommunitymessagingDrawerDrawerfoldermetadataproviderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26676Chk.A00 != i || (bool = AbstractC26676Chk.A01) == null) ? AbstractC26676Chk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    c27861DAv.A06 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c27861DAv.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27861DAv.A06 != C1Y5.A03;
    }

    public static boolean A02(C27861DAv c27861DAv) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c27861DAv.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27861DAv.A05;
            c1ye.A02("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.custombadgetextmetadataprovider.CustomBadgeTextMetadataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27861DAv.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.CommunitymessagingDrawerDrawerfoldermetadataproviderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26676Chk.A00 != i || (bool = AbstractC26676Chk.A01) == null) ? AbstractC26676Chk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c27861DAv.A01;
                        FbUserSession fbUserSession = c27861DAv.A02;
                        C24750yX.A0H(context, 1, fbUserSession);
                        CustomBadgeTextMetadataProviderImplementation customBadgeTextMetadataProviderImplementation = new CustomBadgeTextMetadataProviderImplementation();
                        customBadgeTextMetadataProviderImplementation.A00 = context;
                        customBadgeTextMetadataProviderImplementation.A01 = fbUserSession;
                        customBadgeTextMetadataProviderImplementation.A02 = AnonymousClass016.A01(C22592AoB.A00(customBadgeTextMetadataProviderImplementation, 11));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27861DAv.A04 = customBadgeTextMetadataProviderImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c27861DAv.A07 = obj;
                } catch (Exception e) {
                    c27861DAv.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27861DAv.A07 != C1Y5.A03;
    }

    public static boolean A03(C27861DAv c27861DAv) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27861DAv.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27861DAv.A05;
            c1ye.A02("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.div3invitemetadataprovider.DIv3InviteMetadataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27861DAv.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.CommunitymessagingDrawerDrawerfoldermetadataproviderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26676Chk.A00 != i || (bool = AbstractC26676Chk.A01) == null) ? AbstractC26676Chk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    c27861DAv.A08 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c27861DAv.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27861DAv.A08 != C1Y5.A03;
    }

    public static boolean A04(C27861DAv c27861DAv) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27861DAv.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27861DAv.A05;
            c1ye.A02("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.memberstatusmetadataprovider.MemberStatusMetadataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27861DAv.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.CommunitymessagingDrawerDrawerfoldermetadataproviderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26676Chk.A00 != i || (bool = AbstractC26676Chk.A01) == null) ? AbstractC26676Chk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    c27861DAv.A09 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c27861DAv.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27861DAv.A09 != C1Y5.A03;
    }

    public static boolean A05(C27861DAv c27861DAv) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27861DAv.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27861DAv.A05;
            c1ye.A02("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.mutedcommunitymetadataprovider.MutedCommunityMetadataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27861DAv.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.CommunitymessagingDrawerDrawerfoldermetadataproviderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26676Chk.A00 != i || (bool = AbstractC26676Chk.A01) == null) ? AbstractC26676Chk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    c27861DAv.A0A = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c27861DAv.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27861DAv.A0A != C1Y5.A03;
    }

    public static boolean A06(C27861DAv c27861DAv) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c27861DAv.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27861DAv.A05;
            c1ye.A02("messaging.navigation.home.drawer.drawerfoldermetadataprovider.badgecountmetadataprovider.BadgeCountMetadataProviderImplementation");
            try {
                try {
                    C4H2 c4h2 = c27861DAv.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.home.drawer.plugins.drawerfoldermetadataprovider.NavigationHomeDrawerDrawerfoldermetadataproviderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQT.A00;
                        if (i2 != i || (bool = CQT.A01) == null) {
                            if (CQT.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.navigation.home.drawer.drawerfoldermetadataprovider.NavigationHomeDrawerDrawerfoldermetadataproviderKillSwitch");
                                try {
                                    try {
                                        CQT.A01 = true;
                                        CQT.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = CQT.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    c27861DAv.A0B = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    c27861DAv.A0B = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27861DAv.A0B != C1Y5.A03;
    }
}
