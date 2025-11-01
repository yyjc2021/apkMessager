package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.broadcastchats.plugins.creation.navigation.implementation.DiscoverablePublicBroadcastChatCreationNavigation;
import com.facebook.messaging.publicchats.plugins.creation.navigation.implementation.DiscoverablePublicChatCreationNavigation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.D3b, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27766D3b {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public InterfaceC875145m A03;
    public C1YE A04;
    public DiscoverablePublicBroadcastChatCreationNavigation A05;
    public CJW A06;
    public DiscoverablePublicChatCreationNavigation A07;
    public boolean A08;
    public Object A09;
    public Object A0A;

    public static boolean A00(C27766D3b c27766D3b) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c27766D3b.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27766D3b.A04;
            c1ye.A02("messaging.publicchats.broadcastchats.creation.navigation.implementation.DiscoverablePublicBroadcastChatCreationNavigation");
            try {
                try {
                    C4H2 c4h2 = c27766D3b.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.broadcastchats.plugins.creation.navigation.PublicchatsBroadcastchatsCreationNavigationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQV.A00;
                        if (i2 != i || (bool = CQV.A01) == null) {
                            if (CQV.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.publicchats.broadcastchats.creation.navigation.PublicchatsBroadcastchatsCreationNavigationKillSwitch");
                                try {
                                    try {
                                        CQV.A01 = true;
                                        CQV.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = CQV.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue && c27766D3b.A08) {
                        FbUserSession fbUserSession = c27766D3b.A01;
                        Context context = c27766D3b.A00;
                        InterfaceC875145m interfaceC875145m = c27766D3b.A03;
                        CJW cjw = c27766D3b.A06;
                        C18Q.A0J(1, fbUserSession, context, interfaceC875145m, cjw);
                        DiscoverablePublicBroadcastChatCreationNavigation discoverablePublicBroadcastChatCreationNavigation = new DiscoverablePublicBroadcastChatCreationNavigation();
                        discoverablePublicBroadcastChatCreationNavigation.A01 = fbUserSession;
                        discoverablePublicBroadcastChatCreationNavigation.A00 = context;
                        discoverablePublicBroadcastChatCreationNavigation.A02 = interfaceC875145m;
                        discoverablePublicBroadcastChatCreationNavigation.A03 = cjw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27766D3b.A05 = discoverablePublicBroadcastChatCreationNavigation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c27766D3b.A09 = obj;
                } catch (Exception e2) {
                    c27766D3b.A09 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27766D3b.A09 != C1Y5.A03;
    }

    public static boolean A01(C27766D3b c27766D3b) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c27766D3b.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27766D3b.A04;
            c1ye.A02("messaging.publicchats.creation.navigation.implementation.DiscoverablePublicChatCreationNavigation");
            try {
                try {
                    C4H2 c4h2 = c27766D3b.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.creation.navigation.PublicchatsCreationNavigationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQW.A00;
                        if (i2 != i || (bool = CQW.A01) == null) {
                            if (CQW.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.publicchats.creation.navigation.PublicchatsCreationNavigationKillSwitch");
                                try {
                                    try {
                                        CQW.A01 = C18P.A0b(C1CO.A08(), 36318990779300628L);
                                        CQW.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = CQW.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue && (!c27766D3b.A08)) {
                        FbUserSession fbUserSession = c27766D3b.A01;
                        Context context = c27766D3b.A00;
                        InterfaceC875145m interfaceC875145m = c27766D3b.A03;
                        CJW cjw = c27766D3b.A06;
                        C18Q.A0J(1, fbUserSession, context, interfaceC875145m, cjw);
                        DiscoverablePublicChatCreationNavigation discoverablePublicChatCreationNavigation = new DiscoverablePublicChatCreationNavigation();
                        discoverablePublicChatCreationNavigation.A01 = fbUserSession;
                        discoverablePublicChatCreationNavigation.A00 = context;
                        discoverablePublicChatCreationNavigation.A02 = interfaceC875145m;
                        discoverablePublicChatCreationNavigation.A03 = cjw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27766D3b.A07 = discoverablePublicChatCreationNavigation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c27766D3b.A0A = obj;
                } catch (Exception e2) {
                    c27766D3b.A0A = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27766D3b.A0A != C1Y5.A03;
    }
}
