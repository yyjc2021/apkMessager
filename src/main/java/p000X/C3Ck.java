package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.MobileConfigDependenciesInFBApps;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3Ck */
/* loaded from: classes2.dex */
public final class C3Ck {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public String A03;
    public Set A04;
    public InterfaceC12750aj A05;
    public InterfaceC76703fo A06;

    public synchronized InterfaceC76703fo A00() {
        C0M4 c0m4;
        C02P c02p = (C02P) C272118f.A01(131141);
        if (c02p == C02P.A0Q) {
            C18960nH.A02(C3Ck.class, "PageID MC usage in Messenger. Please note this is not supported as of July 28, 2025. Messenger was added as an exception to resolve a launch blocker T232416561.");
        }
        if (!this.A04.contains(c02p)) {
            throw AnonymousClass001.A0T(String.format("Unsupported product %s for PageId MobileConfig", c02p));
        }
        if (this.A06 == null) {
            C1B0 c1b0A00 = AbstractC27641Ak.A00(FbInjector.A00(), C271818c.A00(65919), C271818c.A00(16950), C271818c.A00(131767), null, null, this.A00, new InterfaceC75853dk() { // from class: X.3SR
                @Override // p000X.InterfaceC75853dk
                public final String BMS() {
                    return AbstractC10760Rg.A0Z(this.A00.A03, "_pageid");
                }
            }, (C49Q) C272118f.A01(131569), new C3SV(), (C1D4) AbstractC272018e.A05(131097), C272118f.A02(96), 3);
            this.A06 = c1b0A00;
            C1B0 c1b0A002 = AbstractC98824jb.A00(c1b0A00);
            if (c1b0A002 != null) {
                boolean zIsValid = false;
                try {
                    try {
                        c0m4 = this.A02;
                        C18N.A0U(c0m4).markerStart(13634889);
                        final C27671An c27671An = (C27671An) this.A01.get();
                        final C1B0 c1b0A003 = AbstractC98824jb.A00(c1b0A00);
                        if (c1b0A003 != null) {
                            C0M4 c0m42 = c27671An.A04;
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(c0m42);
                            AtomicBoolean atomicBoolean = c1b0A003.A0C;
                            lightweightQuickPerformanceLoggerA0U.markerAnnotate(13634889, "JavaManagerAlreadyInited", atomicBoolean.get());
                            c1b0A003.A0O(true);
                            C18N.A0U(c0m42).markerPoint(13634889, AbstractC10760Rg.A0Z("initJavaManagerSuccessful: ", atomicBoolean.get() ? "true" : "false"));
                            if (!atomicBoolean.get() || c1b0A003.Axm().getLatestHandle() == null) {
                                c1b0A003.A0L();
                            } else {
                                C18N.A14(c27671An.A01).execute(C0w1.A01(new Runnable() { // from class: X.3YK
                                    public static final String __redex_internal_original_name = "MobileConfigInitUtils$1";

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        c1b0A003.A0L();
                                    }
                                }, "MobileConfigInitUtils", 0));
                            }
                            C18N.A0U(c0m42).markerPoint(13634889, AbstractC10760Rg.A0Z("C++ manager process: ", atomicBoolean.get() ? "scheduled" : "done"));
                        }
                        InterfaceC90144Im interfaceC90144ImAxm = c1b0A002.Axm();
                        zIsValid = interfaceC90144ImAxm.isValid();
                        c1b0A002.A0L();
                        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(interfaceC90144ImAxm);
                        if (mobileConfigManagerHolderImplA00 != null && !mobileConfigManagerHolderImplA00.isNetworkServiceSet() && MobileConfigDependenciesInFBApps.setNetworkServiceInternal(mobileConfigManagerHolderImplA00, (TigonServiceHolder) this.A05.get(), true)) {
                            mobileConfigManagerHolderImplA00.SET_NETWORK_SERVICE_SIGNAL.countDown();
                        }
                        C18N.A0U(c0m4).markerStart(13636179);
                        C94744c8 c94744c8 = new C94744c8();
                        c94744c8.A00 = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                        c94744c8.A02 = C0RG.A0C;
                        AbstractC272018e.A05(66103);
                        c94744c8.A05 = false;
                        c94744c8.A06 = false;
                        c94744c8.A04 = true;
                        C18N.A0U(c0m4).markerEnd(13636179, interfaceC90144ImAxm.updateConfigs(c94744c8) ? (short) 2 : (short) 3);
                    } catch (Exception e) {
                        if (!(e instanceof IOException)) {
                            ((C1072952e) this.A00.get()).A01(C3Ck.class.toString(), e, 13636740);
                        }
                        c0m4 = this.A02;
                    }
                    C18N.A0U(c0m4).markerEnd(13634889, zIsValid ? (short) 2 : (short) 3);
                } catch (Throwable th) {
                    C18N.A0U(this.A02).markerEnd(13634889, zIsValid ? (short) 2 : (short) 3);
                    throw th;
                }
            }
        }
        return this.A06;
    }
}
