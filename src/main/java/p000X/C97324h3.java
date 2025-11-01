package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.model.upi.AppState;
import com.facebook.realtime.requeststream.streamref.NativeStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4h3 */
/* loaded from: classes4.dex */
public final class C97324h3 implements InterfaceC76543fW, InterfaceC90414Jv {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final Context A08 = C18N.A0D();
    public final C273418w A05 = C273518x.A00(132695);
    public final C273418w A06 = C273518x.A00(67273);
    public final C273418w A03 = C273518x.A00(67028);
    public final C273418w A04 = C273518x.A00(67561);
    public final C273418w A07 = C273318u.A00(98534);

    private final boolean A00(final FbUserSession fbUserSession, final C1YM c1ym, final SYG syg) {
        if (((C16390h0) ((C27183CqE) C273418w.A0D(this.A07)).A01.getValue()).A4j) {
            if (this.A01) {
                return true;
            }
            this.A01 = true;
        }
        final C1YG c1ygA00 = C1YG.A00(this.A08, fbUserSession);
        C1YI c1yi = c1ygA00.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1yi.A02;
        c1ye.A05(C18M.A00(542), "markRSTransportInitStart");
        try {
            if (C1YI.A00(c1yi)) {
                C18N.A1G(c1ye, "markRSTransportInitStart", atomicIntegerA15);
                try {
                    try {
                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                        synchronized (c31941XhA03) {
                            C31941Xh.A01(c31941XhA03, "rs_transport_init_start", "rs_transport_init_start");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            c1ye.A00();
            if (((C1Y1) C273418w.A0D(this.A06)).A00() == C0RG.A0C) {
                C5FW c5fw = (C5FW) C273418w.A0D(this.A04);
                if (C273418w.A0D(c5fw.A00) != C02P.A0D && c5fw.A03 && !this.A00) {
                    C272118f.A01(65938);
                    this.A00 = true;
                }
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (!mobileConfigUnsafeContext.Ac4(36314996459971905L)) {
                c1ygA00.A05();
                boolean zA01 = A01(fbUserSession, c1ym, syg, this);
                this.A01 = false;
                return zA01;
            }
            C1I7 c1i7A0M = C18P.A0M();
            C1IT c1it = (C1IT) C273418w.A0D(this.A03);
            c1i7A0M.A01 = new Runnable() { // from class: X.3aA
                public static final String __redex_internal_original_name = "PresenceRequestStreamTransport$initiatePresenceRequest$1";

                @Override // java.lang.Runnable
                public final void run() {
                    c1ygA00.A05();
                    C97324h3 c97324h3 = this;
                    C97324h3.A01(fbUserSession, c1ym, syg, c97324h3);
                    synchronized (c97324h3) {
                        c97324h3.A01 = false;
                    }
                }
            };
            c1i7A0M.A03("InitializeRequestStream");
            c1i7A0M.A03 = "Other";
            String strBGD = mobileConfigUnsafeContext.BGD(36877946413450085L);
            C24750yX.A0C(strBGD);
            c1i7A0M.A02(strBGD);
            c1it.A03(c1i7A0M.A01(), "KeepExisting");
            return true;
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    public static final boolean A01(FbUserSession fbUserSession, C1YM c1ym, SYG syg, C97324h3 c97324h3) {
        boolean zA01;
        try {
            if (((C1Y1) C273418w.A0D(c97324h3.A06)).A00() == C0RG.A0C) {
                C5Fa c5Fa = (C5Fa) C273418w.A0D(c97324h3.A05);
                C24750yX.A0F(c1ym);
                synchronized (c5Fa) {
                    try {
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0H(syg, 1, c1ym);
                        zA01 = C5Fa.A01(fbUserSession, c1ym, syg, c5Fa, true);
                    } finally {
                    }
                }
            } else {
                C5Fa c5Fa2 = (C5Fa) C273418w.A0D(c97324h3.A05);
                C24750yX.A0F(c1ym);
                synchronized (c5Fa2) {
                    try {
                        C24750yX.A0G(fbUserSession, 0);
                        C18P.A1I(syg, c1ym);
                        zA01 = C5Fa.A01(fbUserSession, c1ym, syg, c5Fa2, false);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            c97324h3.A02 = true;
            return zA01;
        } catch (AbstractC79203mA e) {
            C18960nH.A0H("PresenceRequestStreamTransport", "/maybeCreatePresenceRequestStream error", e);
            return false;
        }
    }

    @Override // p000X.InterfaceC76543fW
    public synchronized boolean AE8(Integer num) {
        boolean z;
        if (this.A02) {
            C5Fa c5Fa = (C5Fa) C273418w.A0D(this.A05);
            synchronized (c5Fa) {
                C5FW c5fw = (C5FW) C273418w.A0D(c5Fa.A05);
                if (C273418w.A0D(c5fw.A00) == C02P.A0D && c5fw.A04) {
                    C5Fa.A00(SYG.AdditionalContactsPolling, c5Fa);
                } else {
                    NativeStream nativeStream = c5Fa.A02;
                    if (nativeStream == null) {
                        z = false;
                    } else {
                        nativeStream.cancel();
                        c5Fa.A02 = null;
                        c5Fa.A01 = null;
                        c5Fa.A03 = false;
                    }
                }
                z = true;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // p000X.InterfaceC76543fW
    public boolean AFr(Integer num) {
        return false;
    }

    @Override // p000X.InterfaceC76543fW
    public boolean ALR(C1YM c1ym) {
        return false;
    }

    @Override // p000X.InterfaceC76543fW
    public synchronized boolean BU8(FbUserSession fbUserSession, C1YM c1ym) {
        C24750yX.A0G(fbUserSession, 0);
        return A00(fbUserSession, c1ym, SYG.BuddyListPolling);
    }

    @Override // p000X.InterfaceC76543fW
    public synchronized void BU9(C1YM c1ym) {
        A00(C1BN.A08(AbstractC272018e.A05(65552)), c1ym, SYG.AdditionalContactsPolling);
    }

    @Override // p000X.InterfaceC76543fW
    public synchronized boolean BXw() {
        boolean zA1S;
        if (this.A02) {
            C5Fa c5Fa = (C5Fa) C273418w.A0D(this.A05);
            synchronized (c5Fa) {
                zA1S = AnonymousClass001.A1S(c5Fa.A02);
            }
        } else {
            zA1S = false;
        }
        return zA1S;
    }

    @Override // p000X.InterfaceC76543fW
    public void CqT(C1YM c1ym, AppState appState) {
    }

    @Override // p000X.InterfaceC76543fW
    public synchronized void CrW(String str, List list) {
        if (this.A02) {
            C5Fa c5Fa = (C5Fa) C273418w.A0D(this.A05);
            C24750yX.A0F(list);
            C24750yX.A0F(str);
            c5Fa.A04(str, list);
        }
    }

    @Override // p000X.InterfaceC76543fW
    public boolean D7r() {
        return false;
    }

    @Override // p000X.InterfaceC76543fW
    public synchronized boolean isConnectedOrConnecting() {
        boolean z;
        if (this.A02) {
            C5Fa c5Fa = (C5Fa) C273418w.A0D(this.A05);
            synchronized (c5Fa) {
                int i = c5Fa.A00;
                z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // p000X.InterfaceC90414Jv
    public synchronized void onAppActive() {
        ((C5Fa) this.A05.A00.get()).A03(EnumC110355Fb.ACTIVE, true);
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppPaused() {
    }

    @Override // p000X.InterfaceC90414Jv
    public synchronized void onAppStopped() {
        ((C5Fa) C273418w.A0D(this.A05)).A03(EnumC110355Fb.IDLE, false);
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceActive() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceStopped() {
    }
}
