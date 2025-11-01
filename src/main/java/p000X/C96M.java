package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.publicchats.plugins.seencount.customxmalayoutwrapperdecoration.BroadcastChannelSeenCountCustomXMALayoutWrapper;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.96M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C96M {
    public BroadcastChannelSeenCountCustomXMALayoutWrapper A01;
    public int[] A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final C0X0 A06;
    public final FbUserSession A07;
    public final InterfaceC187048r6 A08;
    public final C181488gO A0A;
    public final Context A0B;
    public final Capabilities A0D;
    public final C4H2 A0C = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A09 = C1YE.A01;

    public C96M(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, Capabilities capabilities) {
        this.A0B = context;
        this.A0A = c181488gO;
        this.A0D = capabilities;
        this.A08 = interfaceC187048r6;
        this.A06 = c0x0;
        this.A07 = fbUserSession;
    }

    public static BroadcastChannelSeenCountCustomXMALayoutWrapper A00(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C24750yX.A0G(interfaceC187048r6, 2);
        BroadcastChannelSeenCountCustomXMALayoutWrapper broadcastChannelSeenCountCustomXMALayoutWrapper = new BroadcastChannelSeenCountCustomXMALayoutWrapper();
        broadcastChannelSeenCountCustomXMALayoutWrapper.A02 = c181488gO;
        broadcastChannelSeenCountCustomXMALayoutWrapper.A01 = interfaceC187048r6;
        broadcastChannelSeenCountCustomXMALayoutWrapper.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return broadcastChannelSeenCountCustomXMALayoutWrapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0036, B:17:0x0042, B:18:0x0044, B:14:0x0033, B:8:0x001f, B:10:0x0027, B:11:0x002c), top: B:30:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C96M c96m) {
        boolean zBooleanValue;
        if (c96m.A03 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c96m.A09;
            c1ye.A02("messaging.pinnedmessages.production.customxmalayoutwrapperdecoration.PinnedCustomXMALayoutWrapperDecorationImplementation");
            try {
                try {
                    Boolean boolBZU = c96m.A0C.BZU("com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C8YY.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C8YY.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c96m.A0A;
                        C24750yX.A0G(c181488gO, 0);
                        Object obj = AbstractC178588aR.A00(c181488gO) ? C1Y5.A02 : C1Y5.A03;
                        c96m.A03 = obj;
                    }
                } catch (Exception e) {
                    c96m.A03 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c96m.A03 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[Catch: Exception -> 0x007c, all -> 0x0082, TryCatch #1 {Exception -> 0x007c, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x004c, B:23:0x005e, B:25:0x006f, B:26:0x0079, B:21:0x005a, B:22:0x005b, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:38:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C96M c96m) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c96m.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c96m.A09;
            c1ye.A02("messaging.publicchats.seencount.customxmalayoutwrapperdecoration.BroadcastChannelSeenCountCustomXMALayoutWrapper");
            try {
                try {
                    Boolean boolBZU = c96m.A0C.BZU("com.facebook.messaging.publicchats.plugins.seencount.PublicchatsSeencountKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183698kf.A00 != i || (bool = AbstractC183698kf.A01) == null) ? AbstractC183698kf.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c96m.A07;
                        C181488gO c181488gO = c96m.A0A;
                        Capabilities capabilities = c96m.A0D;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0H(c181488gO, 1, capabilities);
                        if (C2TH.A07(c181488gO.A05) && capabilities.A00(140)) {
                            if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990783298356L)) {
                                c96m.A01 = A00(fbUserSession, c96m.A08, c181488gO);
                                obj = C1Y5.A02;
                            }
                            c96m.A04 = obj;
                        } else {
                            obj = C1Y5.A03;
                            c96m.A04 = obj;
                        }
                    }
                } catch (Exception e) {
                    c96m.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c96m.A04 != C1Y5.A03;
    }

    public static boolean A03(C96M c96m) {
        boolean zA00;
        Boolean bool;
        if (c96m.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c96m.A09;
            c1ye.A02("messaging.threadview.interfaceextensions.customxmalayoutsendercontext.CustomXMALayoutSenderContextDecoration");
            try {
                try {
                    Boolean boolBZU = c96m.A0C.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    c96m.A05 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    c96m.A05 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c96m.A05 != C1Y5.A03;
    }
}
