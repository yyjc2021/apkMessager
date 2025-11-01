package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.host.mwa.MwaExistance;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import redex.C$StoreFenceHelper;

/* renamed from: X.Olb */
/* loaded from: classes10.dex */
public final class C51176Olb {
    public C205299od A00;

    @NeverInline
    public static C51176Olb A00(Context context, FbUserSession fbUserSession) {
        C205299od c205299od = (C205299od) C1Y5.A00("com_facebook_messaging_wearable_plugins_interfaces_warp_WarpMessengerPluginInterfaceSpec", "All", new Object[]{context, fbUserSession});
        C51176Olb c51176Olb = new C51176Olb();
        c51176Olb.A00 = c205299od;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51176Olb;
    }

    public C51211Omm A01() {
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "getRsysFactories");
        try {
            if (!C1918792e.A00(c1918792e)) {
                return null;
            }
            AbstractC165617oR.A1Q(c1ye, "getRsysFactories", atomicInteger);
            try {
                try {
                    return c1918792e.A05.A0N;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public IHeraHost A02() {
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "getHeraHost");
        try {
            if (!C1918792e.A00(c1918792e)) {
                return null;
            }
            AbstractC165617oR.A1Q(c1ye, "getHeraHost", atomicInteger);
            try {
                try {
                    IHeraHost iHeraHost = c1918792e.A05.A05;
                    if (iHeraHost != null) {
                        return iHeraHost;
                    }
                    throw AnonymousClass001.A0O();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public void A03() {
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "release");
        try {
            int i = c1918792e.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(C1918792e.A00(c1918792e) ? 1 : 0);
                c1918792e.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (C1918792e.A00(c1918792e)) {
                AbstractC165617oR.A1Q(c1ye, "release", atomicInteger);
                try {
                    try {
                        HeraMessengerPluginImplementation heraMessengerPluginImplementation = c1918792e.A05;
                        C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C22689App(heraMessengerPluginImplementation, null, 1), heraMessengerPluginImplementation.A0c, 2);
                        CompletableFuture completableFuture = new CompletableFuture();
                        completableFuture.handle((BiFunction) new C51177Olc(new C51178Old(c42701u9A02)));
                        c42701u9A02.BUu(new S1O(completableFuture, 5));
                        arrayListA0u.add(completableFuture);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = c1918792e.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(C1918792e.A00(c1918792e) ? 1 : 0);
                    c1918792e.A00 = A1N2;
                    i4 = A1N2;
                }
                if (size >= i4) {
                    return;
                } else {
                    arrayListA0u.add(null);
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A04() {
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "enableDebugView");
        try {
            if (!C1918792e.A00(c1918792e)) {
                c1ye.A00();
                return false;
            }
            AbstractC165617oR.A1Q(c1ye, "enableDebugView", atomicInteger);
            try {
                try {
                    return C18N.A1X(C4e7.A00(), 36320949284783071L);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A05() {
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "enableToggleButton");
        try {
            if (!C1918792e.A00(c1918792e)) {
                c1ye.A00();
                return false;
            }
            AbstractC165617oR.A1Q(c1ye, "enableToggleButton", atomicInteger);
            C18P.A18(c1ye);
            return true;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A06() {
        boolean z;
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "isHeraHostActive");
        try {
            if (!C1918792e.A00(c1918792e)) {
                c1ye.A00();
                return false;
            }
            AbstractC165617oR.A1Q(c1ye, "isHeraHostActive", atomicInteger);
            try {
                try {
                    HeraMessengerPluginImplementation heraMessengerPluginImplementation = c1918792e.A05;
                    if (heraMessengerPluginImplementation.A0T.get()) {
                        z = heraMessengerPluginImplementation.A05 != null;
                    }
                    return z;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A07() {
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "isPluginEnabled");
        try {
            if (!C1918792e.A00(c1918792e)) {
                c1ye.A00();
                return false;
            }
            AbstractC165617oR.A1Q(c1ye, "isPluginEnabled", atomicInteger);
            try {
                try {
                    return AbstractC95784e6.A00(c1918792e.A05.A0G);
                } finally {
                    C18P.A18(c1ye);
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0062 A[Catch: Exception -> 0x00e1, all -> 0x00e3, TryCatch #3 {Exception -> 0x00e1, blocks: (B:87:0x001c, B:89:0x002e, B:91:0x0032, B:93:0x0039, B:94:0x003b, B:107:0x005e, B:125:0x008f, B:127:0x0095, B:128:0x0096, B:110:0x0062, B:111:0x0064, B:124:0x008e, B:132:0x009f, B:134:0x00a8, B:138:0x00b1, B:129:0x0097, B:131:0x009b), top: B:152:0x001c, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A08() {
        boolean z;
        C1918792e c1918792e = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "shouldEnableRsysPeerRenderer");
        Boolean boolHasSupportedDeviceForPeerVideo = null;
        try {
            if (!C1918792e.A00(c1918792e)) {
                c1ye.A00();
                return false;
            }
            AbstractC165617oR.A1Q(c1ye, "shouldEnableRsysPeerRenderer", atomicInteger);
            try {
                try {
                    HeraMessengerPluginImplementation heraMessengerPluginImplementation = c1918792e.A05;
                    if (C18N.A1X(C4e7.A00(), 36320949287666675L)) {
                        Transport transport = heraMessengerPluginImplementation.A09;
                        if (transport != null) {
                            boolean z2 = true;
                            if (transport.A05.A07) {
                                Set set = transport.A09;
                                synchronized (set) {
                                    if (!(set instanceof Collection) || !set.isEmpty()) {
                                        Iterator it = set.iterator();
                                        while (it.hasNext()) {
                                            if (((EnumC39954Ixb) it.next()).peerVideoSupported) {
                                                z = true;
                                                break;
                                            }
                                        }
                                    }
                                    z = false;
                                }
                                if (!z) {
                                    Map map = transport.A07;
                                    synchronized (map) {
                                        Collection collectionValues = map.values();
                                        if (collectionValues == null || !collectionValues.isEmpty()) {
                                            Iterator it2 = collectionValues.iterator();
                                            while (it2.hasNext()) {
                                                if (((EnumC39954Ixb) ((Device) it2.next()).A00.A00).peerVideoSupported) {
                                                    break;
                                                }
                                            }
                                        }
                                        z2 = false;
                                    }
                                }
                                boolHasSupportedDeviceForPeerVideo = Boolean.valueOf(z2);
                            }
                        }
                    } else {
                        LinkedDeviceManager linkedDeviceManager = heraMessengerPluginImplementation.A04;
                        if (linkedDeviceManager != null) {
                            boolHasSupportedDeviceForPeerVideo = linkedDeviceManager.hasSupportedDeviceForPeerVideo();
                        }
                    }
                    boolean zIsMwaInstalled = MwaExistance.isMwaInstalled(heraMessengerPluginImplementation.A0G, false);
                    boolean z3 = boolHasSupportedDeviceForPeerVideo != null ? boolHasSupportedDeviceForPeerVideo.booleanValue() : zIsMwaInstalled;
                    WarpLog.Companion companion = WarpLog.Companion;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("shouldEnableRsysPeerRenderer(): device=");
                    sbA0k.append(boolHasSupportedDeviceForPeerVideo);
                    sbA0k.append(", mwa=");
                    sbA0k.append(zIsMwaInstalled);
                    sbA0k.append(", tcp=");
                    sbA0k.append(false);
                    companion.m478d("Hera.MsgrPluginImpl", AbstractC50864Ofz.A17(", result=", sbA0k, z3));
                    return z3;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
