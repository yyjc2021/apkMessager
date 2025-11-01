package com.facebook.messaging.analytics.perf.efficiency.connection;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.C18P;
import p000X.C1GO;
import p000X.C1Uu;
import p000X.C1W0;
import p000X.C1W1;
import p000X.C1W2;
import p000X.C1W3;
import p000X.C1W4;
import p000X.C22500Ame;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C46Z;
import p000X.C61642qt;
import p000X.C62062ra;
import p000X.InterfaceC09490Kz;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90274Jd;

/* loaded from: classes2.dex */
public final class MessagingConnectionBlackoutLogger {
    public static final C273418w A0Q = C273518x.A00(131091);
    public String A00;
    public String A01;
    public AtomicReference A02;
    public boolean A03;
    public final C1Uu A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C1W1 A0B;
    public final C1W4 A0C;
    public final C1W3 A0D;
    public final C1W2 A0E;
    public final C1W0 A0F;
    public final C1W0 A0G;
    public final C1W0 A0H;
    public final List A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final Context A0N;
    public final C273418w A0O;
    public final C273418w A0P;

    public MessagingConnectionBlackoutLogger() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A09 = c273418wA00;
        this.A0P = C273518x.A00(16494);
        this.A05 = C273518x.A00(65725);
        this.A0K = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36313287062920144L);
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A09.A00.get())).Ac4(36313287066786793L);
        this.A0L = zAc4;
        this.A0M = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A09.A00.get())).Ac4(36313287066721256L);
        this.A0J = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A09.A00.get())).Ac4(36313287065672672L);
        this.A0O = C273518x.A00(65824);
        this.A0A = C273518x.A00(65750);
        this.A02 = new AtomicReference(null);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0N = contextA00;
        this.A01 = "";
        this.A06 = C27791Ba.A00(contextA00, 65619);
        this.A07 = C273518x.A00(67666);
        this.A08 = C273518x.A00(66011);
        this.A04 = C1Uu.A06.A00(contextA00);
        C1W0 c1w0 = new C1W0();
        c1w0.A00 = 0;
        c1w0.A0G = null;
        c1w0.A06 = 0;
        c1w0.A0D = null;
        c1w0.A0E = null;
        c1w0.A01 = 0;
        c1w0.A03 = 0;
        c1w0.A07 = 0L;
        c1w0.A0F = XplatRemoteAsset.UNKNOWN;
        c1w0.A02 = 0;
        c1w0.A04 = 0;
        c1w0.A05 = 0;
        c1w0.A0A = null;
        c1w0.A08 = null;
        c1w0.A09 = null;
        c1w0.A0B = null;
        c1w0.A0C = null;
        this.A0F = c1w0;
        C1W0 c1w02 = new C1W0();
        c1w02.A00 = 0;
        c1w02.A0G = null;
        c1w02.A06 = 0;
        c1w02.A0D = null;
        c1w02.A0E = null;
        c1w02.A01 = 0;
        c1w02.A03 = 0;
        c1w02.A07 = 0L;
        c1w02.A0F = XplatRemoteAsset.UNKNOWN;
        c1w02.A02 = 0;
        c1w02.A04 = 0;
        c1w02.A05 = 0;
        c1w02.A0A = null;
        c1w02.A08 = null;
        c1w02.A09 = null;
        c1w02.A0B = null;
        c1w02.A0C = null;
        this.A0H = c1w02;
        C1W0 c1w03 = new C1W0();
        c1w03.A00 = 0;
        c1w03.A0G = null;
        c1w03.A06 = 0;
        c1w03.A0D = null;
        c1w03.A0E = null;
        c1w03.A01 = 0;
        c1w03.A03 = 0;
        c1w03.A07 = 0L;
        c1w03.A0F = XplatRemoteAsset.UNKNOWN;
        c1w03.A02 = 0;
        c1w03.A04 = 0;
        c1w03.A05 = 0;
        c1w03.A0A = null;
        c1w03.A08 = null;
        c1w03.A09 = null;
        c1w03.A0B = null;
        c1w03.A0C = null;
        this.A0G = c1w03;
        this.A0B = new InterfaceC90274Jd() { // from class: X.1W1
            public C1W1() {
            }

            @Override // p000X.InterfaceC90274Jd
            public void Bu8(String str, int i, String str2) {
            }

            @Override // p000X.InterfaceC90274Jd
            public void Bu9() {
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A05(C1BN.A00(), messagingConnectionBlackoutLogger.A0F, messagingConnectionBlackoutLogger, "start_reason_chatd_disconnected", String.valueOf(i), String.valueOf(i2), String.valueOf(i4), String.valueOf(i3), str2, 2, i5);
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuB(int i, int i2, int i3) {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A06(messagingConnectionBlackoutLogger, new C62052rZ(messagingConnectionBlackoutLogger, messagingConnectionBlackoutLogger.A0F, String.valueOf(i), String.valueOf(i2), String.valueOf(i3), 2, 0));
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuC(int i, int i2, String str, int i3, String str2) {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                C1W0 c1w04 = messagingConnectionBlackoutLogger.A0F;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                MessagingConnectionBlackoutLogger.A06(messagingConnectionBlackoutLogger, new C57092h3(C1BN.A06(interfaceC90234Iy), c1w04, messagingConnectionBlackoutLogger, str, str2, i2, i3, 2, i));
            }
        };
        this.A0E = new InterfaceC09490Kz() { // from class: X.1W2
            public C1W2() {
            }

            @Override // p000X.InterfaceC09490Kz
            public void CG9(String str) {
                C24750yX.A0G(str, 0);
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A05(C1BN.A05(C18N.A0D()), messagingConnectionBlackoutLogger.A0H, messagingConnectionBlackoutLogger, "start_reason_mqtt_disconnected", null, null, "", str, null, 1, -1);
            }

            @Override // p000X.InterfaceC09490Kz
            public void CGA(String str) {
                C24750yX.A0G(str, 0);
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A06(messagingConnectionBlackoutLogger, new C62052rZ(messagingConnectionBlackoutLogger, messagingConnectionBlackoutLogger.A0H, null, null, str, 1, 0));
            }

            @Override // p000X.InterfaceC09490Kz
            public void CGB() {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                C1W0 c1w04 = messagingConnectionBlackoutLogger.A0H;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                MessagingConnectionBlackoutLogger.A06(messagingConnectionBlackoutLogger, new C57092h3(C1BN.A06(interfaceC90234Iy), c1w04, messagingConnectionBlackoutLogger, null, null, -1, -1, 1, -1));
            }

            @Override // p000X.InterfaceC09490Kz
            public void CGC(String str) {
                C24750yX.A0G(str, 0);
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A05(C1BN.A05(C18N.A0D()), messagingConnectionBlackoutLogger.A0H, messagingConnectionBlackoutLogger, "start_reason_mqtt_disconnected", null, null, str, null, null, 1, -1);
            }

            @Override // p000X.InterfaceC09490Kz
            public void D1V(String str) {
                C24750yX.A0G(str, 0);
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C43383KeV(messagingConnectionBlackoutLogger, messagingConnectionBlackoutLogger.A0H, str, 1, 0), 1);
            }

            @Override // p000X.InterfaceC09490Kz
            public void D1W(int i, String str) {
                C24750yX.A0G(str, 1);
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C74853by(messagingConnectionBlackoutLogger, messagingConnectionBlackoutLogger.A0H, str, i, 0), 1);
            }
        };
        this.A0D = new C46Z() { // from class: X.1W3
            public C1W3() {
            }

            @Override // p000X.C46Z
            public void BxR() {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                MessagingConnectionBlackoutLogger.A06(messagingConnectionBlackoutLogger, new C57092h3(C1BN.A06(interfaceC90234Iy), messagingConnectionBlackoutLogger.A0G, messagingConnectionBlackoutLogger, null, null, -1, -1, 3, -1));
            }

            @Override // p000X.C46Z
            public void BxU() {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                MessagingConnectionBlackoutLogger.A06(messagingConnectionBlackoutLogger, new C62052rZ(messagingConnectionBlackoutLogger, messagingConnectionBlackoutLogger.A0G, null, null, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3, 0));
            }

            @Override // p000X.C46Z
            public void C0r(Integer num, String str) {
                C24750yX.A0G(num, 1);
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A00;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                C1W0 c1w04 = messagingConnectionBlackoutLogger.A0G;
                String strA00 = AbstractC41881sS.A00(num);
                MessagingConnectionBlackoutLogger.A05(fbUserSessionA06, c1w04, messagingConnectionBlackoutLogger, str, null, strA00, strA00, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, null, 3, -1);
            }
        };
        this.A0C = new C1W4(this);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(1, 2);
        this.A0I = arrayListA1E;
        if (zAc4) {
            arrayListA1E.add(3);
        }
    }

    public static final FbNetworkManager A00(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger) {
        return (FbNetworkManager) messagingConnectionBlackoutLogger.A0O.A00.get();
    }

    public static final C1W0 A01(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, int i) {
        if (i == 1) {
            return messagingConnectionBlackoutLogger.A0H;
        }
        if (i == 2) {
            return messagingConnectionBlackoutLogger.A0F;
        }
        if (i == 3) {
            return messagingConnectionBlackoutLogger.A0G;
        }
        C1W0 c1w0 = new C1W0();
        c1w0.A00 = 0;
        c1w0.A0G = null;
        c1w0.A06 = 0;
        c1w0.A0D = null;
        c1w0.A0E = null;
        c1w0.A01 = 0;
        c1w0.A03 = 0;
        c1w0.A07 = 0L;
        c1w0.A0F = XplatRemoteAsset.UNKNOWN;
        c1w0.A02 = 0;
        c1w0.A04 = 0;
        c1w0.A05 = 0;
        c1w0.A0A = null;
        c1w0.A08 = null;
        c1w0.A09 = null;
        c1w0.A0B = null;
        c1w0.A0C = null;
        return c1w0;
    }

    public static final QuickPerformanceLogger A02(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger) {
        return (QuickPerformanceLogger) messagingConnectionBlackoutLogger.A0P.A00.get();
    }

    @NeverInline
    public static final String A03(int i) {
        return i == 1 ? "mqtt" : i == 2 ? DGWRegionHintManager.SERVICE_KEY_CHATD : i == 3 ? "dgw" : XplatRemoteAsset.UNKNOWN;
    }

    public static final String A04(C61642qt c61642qt) {
        String strA0x = AbstractC10760Rg.A0x(C24750yX.areEqual(c61642qt.A06, true) ? "VPN;" : "NotVPN;", C24750yX.areEqual(c61642qt.A03, true) ? "Metered;" : "NotMetered;", C24750yX.areEqual(c61642qt.A04, true) ? "Validated;" : "NotValidated;", C24750yX.areEqual(c61642qt.A02, true) ? "Captive;" : "NotCaptive;");
        C24750yX.A0C(strA0x);
        return strA0x;
    }

    public static final void A05(FbUserSession fbUserSession, C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2) {
        A06(messagingConnectionBlackoutLogger, new C62062ra(messagingConnectionBlackoutLogger, c1w0, fbUserSession, str, str2, str3, str4, str5, str6, i, i2, 0));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger) */
    public static final synchronized void A06(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, Function0 function0) {
        synchronized (messagingConnectionBlackoutLogger) {
            if (messagingConnectionBlackoutLogger.A0K) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger) */
    public static final synchronized void A07(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, Function0 function0) {
        synchronized (messagingConnectionBlackoutLogger) {
            if (messagingConnectionBlackoutLogger.A0K && !((C1GO) messagingConnectionBlackoutLogger.A05.A00.get()).A0I()) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger) */
    public static final synchronized void A08(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, Function0 function0, int i) {
        synchronized (messagingConnectionBlackoutLogger) {
            if (messagingConnectionBlackoutLogger.A0K && A02(messagingConnectionBlackoutLogger).isMarkerOn(729356106, i) && !((C1GO) C273418w.A0D(messagingConnectionBlackoutLogger.A05)).A0I()) {
                function0.invoke();
            }
        }
    }

    public final void A09() {
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            A08(this, new C22500Ame(iA08, 0, A01(this, iA08), this), iA08);
        }
    }

    public final void A0A() {
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            A08(this, new C22500Ame(iA08, 1, A01(this, iA08), this), iA08);
        }
    }
}
