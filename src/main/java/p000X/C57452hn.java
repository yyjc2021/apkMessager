package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.tigon.TigonErrorException;
import com.facebook.zero.common.zerobalance.ZeroBalanceConfigs;
import com.facebook.zero.zerobalance.ping.ZeroPaidPingManager;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpResponse;

/* renamed from: X.2hn */
/* loaded from: classes2.dex */
public final class C57452hn implements InterfaceC76283et {
    public String A05;
    public final C57412hj A0E = (C57412hj) C272118f.A01(132696);
    public final ScheduledExecutorService A0F = (ScheduledExecutorService) C272118f.A01(16427);
    public final ExecutorService A0B = (ExecutorService) C272118f.A01(16421);
    public final FbSharedPreferences A09 = (FbSharedPreferences) C272118f.A01(65663);
    public final C57462ho A0D = (C57462ho) AbstractC272018e.A05(148496);
    public final C0Js A06 = (C0Js) C272118f.A01(65750);
    public final C0M4 A07 = new C271818c(115175);
    public final C0M4 A0C = new C271818c(49646);
    public final C0M4 A08 = new C271818c(148494);
    public long A02 = 0;
    public final Set A0A = Collections.newSetFromMap(new ConcurrentHashMap());
    public ZeroBalanceConfigs A03 = null;
    public int A01 = 0;
    public int A00 = 0;
    public AtomicInteger A04 = new AtomicInteger(0);

    public static C5F2 A00(C57452hn c57452hn) {
        return (C5F2) c57452hn.A07.get();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.2hn) */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A01(C3MA c3ma, C57452hn c57452hn, String str, long j) {
        synchronized (c57452hn) {
            int i = c57452hn.A00;
            int i2 = c57452hn.A01;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (mobileConfigUnsafeContext.Ac4(36311277023595494L)) {
                i = c3ma.A00;
                i2 = c3ma.A01;
            }
            boolean z = true;
            if (i2 != 408) {
                boolean z2 = i == 408;
                if (i2 >= 301 && i2 <= 307 && i == 200) {
                    z = false;
                }
                boolean z3 = mobileConfigUnsafeContext.Ac4(36311277023792105L) ? false : z;
                if (z2) {
                    A00(c57452hn).A04(j, "zbd_failed", "redirect ping timed out");
                } else {
                    String strA0C = AbstractC10760Rg.A0C(i2, i, "Paid Response Code: ", ", Free Response Code: ");
                    if (z3) {
                        A00(c57452hn).A03(j, "data_balance_detected", strA0C);
                    } else if (mobileConfigUnsafeContext.Ac4(36311277020777432L)) {
                        ((ZeroPaidPingManager) c57452hn.A0C.get()).A00(j);
                        C5F2 c5f2A00 = A00(c57452hn);
                        UserFlowLogger userFlowLoggerA00 = C5F2.A00(c5f2A00);
                        if (!c5f2A00.A01) {
                            j = c5f2A00.A00;
                        }
                        userFlowLoggerA00.flowMarkPoint(j, "zero_balance_detected", strA0C);
                    } else {
                        A00(c57452hn).A03(j, "zero_balance_detected", strA0C);
                    }
                    Iterator it = c57452hn.A0A.iterator();
                    while (it.hasNext()) {
                        ((C57472hp) it.next()).A00(z3 ? EnumC57432hl.FULL_BALANCE : EnumC57432hl.NO_BALANCE, str);
                    }
                    c57452hn.A04.set(0);
                    c57452hn.A00 = 0;
                    c57452hn.A01 = 0;
                }
            }
        }
    }

    @Override // p000X.InterfaceC76283et
    public synchronized void AE1() {
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x009c  */
    @Override // p000X.InterfaceC76283et
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Integer ChD(final String str, final long j) {
        Integer num;
        ZeroBalanceConfigs zeroBalanceConfigsA00 = this.A0D.A00();
        this.A03 = zeroBalanceConfigsA00;
        if (zeroBalanceConfigsA00 == null) {
            A00(this).A02(j, "zbd_missing_configs");
        }
        final FbUserSession fbUserSessionA05 = C1BN.A05(FbInjector.A00());
        boolean z = false;
        if (!this.A09.Ac7(C18N.A0T(C18O.A0N().A0B), false) && !C18N.A1X(C1CO.A08(), 36311277023792105L)) {
            if (this.A06.now() - this.A02 < (this.A03 != null ? r2.mZbDisableInterval : C18N.A0B(C1CO.A08(), 36592751998207045L)) * 1000) {
                if (str.equals("fetch_batch_feed")) {
                    z = true;
                }
            }
        }
        if (z) {
            A00(this).A04(j, "zbd_failed", "ping disabled due to cool-down");
            num = "periodic".equals(this.A05) ? C0RG.A0C : C0RG.A01;
        } else if (str != "upsell_flow_end") {
            boolean z2 = str == "upsell_flow_start";
            ZeroBalanceConfigs zeroBalanceConfigs = this.A03;
            String strA0v = zeroBalanceConfigs != null ? zeroBalanceConfigs.mZbPingURL : C18N.A0v(C1CO.A08(), 36874226975048003L);
            C2mC c2mC = AbstractC59312mB.A04;
            if (c2mC.A04(fbUserSessionA05)) {
                C24750yX.A0H(fbUserSessionA05, 0, strA0v);
                if (c2mC.A04(fbUserSessionA05)) {
                    strA0v = "https://portal.fb.com/mobile/redirect/debug";
                }
            }
            ZeroBalanceConfigs zeroBalanceConfigs2 = this.A03;
            String strA0v2 = zeroBalanceConfigs2 != null ? zeroBalanceConfigs2.mZbPingFreePixel : C18N.A0v(C1CO.A08(), 36874226974982466L);
            if (c2mC.A04(fbUserSessionA05)) {
                C24750yX.A0H(fbUserSessionA05, 0, strA0v2);
                if (c2mC.A04(fbUserSessionA05)) {
                    strA0v2 = "https://z-m-portal.fb.com/mobile/redirect/debug";
                }
            }
            if (AbstractC29281Ij.A0A(strA0v) || AbstractC29281Ij.A0A(strA0v2)) {
                if (z2) {
                    A01(new C3MA(this), this, str, j);
                }
                A00(this).A04(j, "zbd_failed", "missing ping url");
                num = C0RG.A0j;
            } else {
                C1BN.A0F(FbInjector.A00(), null);
                if (C18N.A1X(C1CO.A08(), 36311277022350300L)) {
                    ((C53899QiF) this.A08.get()).A02("zero_balance_redirect", str);
                }
                C57412hj c57412hj = this.A0E;
                ListenableFuture listenableFutureA00 = c57412hj.A00(strA0v);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ScheduledExecutorService scheduledExecutorService = this.A0F;
                ListenableFuture listenableFutureA08 = C1E6.A08(listenableFutureA00, scheduledExecutorService, timeUnit, 30L);
                ListenableFuture listenableFutureA082 = C1E6.A08(c57412hj.A00(strA0v2), scheduledExecutorService, timeUnit, 30L);
                A00(this).A02(j, "zbd_ping_fired");
                this.A02 = this.A06.now();
                final C3MA c3ma = new C3MA(this);
                final boolean z3 = true;
                final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C4LW c4lw = new C4LW() { // from class: X.3VL
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x002a A[ORIG_RETURN, RETURN] */
                    @Override // p000X.C4LW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onFailure(Throwable th) {
                        C3MA c3ma2;
                        int i;
                        C57452hn c57452hn;
                        C5F2 c5f2A00;
                        long j2;
                        String str2;
                        boolean z4;
                        int i2;
                        if (z3) {
                            if (th == null) {
                                c3ma2 = c3ma;
                                C3MA.A01(c3ma2, 0);
                                c57452hn = this;
                                c57452hn.A01 = 0;
                                c5f2A00 = C57452hn.A00(c57452hn);
                                j2 = j;
                                str2 = "paid ping failure";
                                c5f2A00.A04(j2, "zbd_failed", str2);
                                if (!C18N.A1X(interfaceC90164IoA08, 36311277023595494L)) {
                                    return;
                                }
                            } else {
                                if (th instanceof TimeoutException) {
                                    c3ma2 = c3ma;
                                    i2 = 408;
                                } else {
                                    Throwable cause = th;
                                    while ((cause instanceof IOException) && !(cause instanceof TigonErrorException)) {
                                        cause = cause.getCause();
                                    }
                                    if (cause != null) {
                                        th = cause;
                                    }
                                    if (th instanceof TigonErrorException) {
                                        String str3 = ((TigonErrorException) th).tigonError.analyticsDetail;
                                        i2 = 408;
                                        if (!str3.startsWith("ingress timeout") && (str3.endsWith("SSL error") || str3.endsWith("(Network is unreachable)") || (!str3.contains("SSL connect timed out") && (str3.contains("StreamUnacknowledged") || !str3.contains("connect timed out"))))) {
                                            i2 = 0;
                                        }
                                        c3ma2 = c3ma;
                                    } else {
                                        c3ma2 = c3ma;
                                        i2 = 0;
                                    }
                                }
                                C3MA.A01(c3ma2, i2);
                                c57452hn = this;
                                c57452hn.A01 = i2;
                            }
                        } else if (th == null) {
                            c57452hn = this;
                            c57452hn.A00 = 0;
                            c3ma2 = c3ma;
                            C3MA.A00(c3ma2, 0);
                            c5f2A00 = C57452hn.A00(c57452hn);
                            j2 = j;
                            str2 = "free ping failure";
                            c5f2A00.A04(j2, "zbd_failed", str2);
                            if (!C18N.A1X(interfaceC90164IoA08, 36311277023595494L)) {
                            }
                        } else {
                            if (th instanceof TimeoutException) {
                                c3ma2 = c3ma;
                                i = 408;
                            } else {
                                Throwable cause2 = th;
                                while ((cause2 instanceof IOException) && !(cause2 instanceof TigonErrorException)) {
                                    cause2 = cause2.getCause();
                                }
                                if (cause2 != null) {
                                    th = cause2;
                                }
                                if (th instanceof TigonErrorException) {
                                    String str4 = ((TigonErrorException) th).tigonError.analyticsDetail;
                                    i = 408;
                                    if (!str4.startsWith("ingress timeout") && (str4.endsWith("SSL error") || str4.endsWith("(Network is unreachable)") || (!str4.contains("SSL connect timed out") && (str4.contains("StreamUnacknowledged") || !str4.contains("connect timed out"))))) {
                                        i = 0;
                                    }
                                    c3ma2 = c3ma;
                                } else {
                                    c3ma2 = c3ma;
                                    i = 0;
                                }
                            }
                            C3MA.A00(c3ma2, i);
                            c57452hn = this;
                            c57452hn.A00 = i;
                        }
                        if (C18N.A1X(interfaceC90164IoA08, 36311277023595494L)) {
                            synchronized (c3ma2) {
                                if (c3ma2.A03) {
                                    z4 = c3ma2.A02;
                                }
                            }
                            if (!z4) {
                                return;
                            }
                        } else if (c57452hn.A04.incrementAndGet() < 2) {
                            return;
                        }
                        C57452hn.A01(c3ma2, c57452hn, str, j);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
                    @Override // p000X.C4LW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        C3MA c3ma2;
                        boolean z4;
                        HttpResponse httpResponse = (HttpResponse) obj;
                        int statusCode = httpResponse.getStatusLine().getStatusCode();
                        httpResponse.getFirstHeader("location");
                        boolean z5 = z3;
                        C57452hn c57452hn = this;
                        if (z5) {
                            c57452hn.A01 = statusCode;
                            c3ma2 = c3ma;
                            C3MA.A01(c3ma2, statusCode);
                        } else {
                            c57452hn.A00 = statusCode;
                            c3ma2 = c3ma;
                            C3MA.A00(c3ma2, statusCode);
                        }
                        if (C18N.A1X(interfaceC90164IoA08, 36311277023595494L)) {
                            synchronized (c3ma2) {
                                if (c3ma2.A03) {
                                    z4 = c3ma2.A02;
                                }
                            }
                            if (!z4) {
                                return;
                            }
                        } else if (c57452hn.A04.incrementAndGet() < 2) {
                            return;
                        }
                        C57452hn.A01(c3ma2, c57452hn, str, j);
                    }
                };
                final boolean z4 = false;
                final InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                C4LW c4lw2 = new C4LW() { // from class: X.3VL
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0123  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x002a A[ORIG_RETURN, RETURN] */
                    @Override // p000X.C4LW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onFailure(Throwable th) {
                        C3MA c3ma2;
                        int i;
                        C57452hn c57452hn;
                        C5F2 c5f2A00;
                        long j2;
                        String str2;
                        boolean z42;
                        int i2;
                        if (z4) {
                            if (th == null) {
                                c3ma2 = c3ma;
                                C3MA.A01(c3ma2, 0);
                                c57452hn = this;
                                c57452hn.A01 = 0;
                                c5f2A00 = C57452hn.A00(c57452hn);
                                j2 = j;
                                str2 = "paid ping failure";
                                c5f2A00.A04(j2, "zbd_failed", str2);
                                if (!C18N.A1X(interfaceC90164IoA082, 36311277023595494L)) {
                                    return;
                                }
                            } else {
                                if (th instanceof TimeoutException) {
                                    c3ma2 = c3ma;
                                    i2 = 408;
                                } else {
                                    Throwable cause = th;
                                    while ((cause instanceof IOException) && !(cause instanceof TigonErrorException)) {
                                        cause = cause.getCause();
                                    }
                                    if (cause != null) {
                                        th = cause;
                                    }
                                    if (th instanceof TigonErrorException) {
                                        String str3 = ((TigonErrorException) th).tigonError.analyticsDetail;
                                        i2 = 408;
                                        if (!str3.startsWith("ingress timeout") && (str3.endsWith("SSL error") || str3.endsWith("(Network is unreachable)") || (!str3.contains("SSL connect timed out") && (str3.contains("StreamUnacknowledged") || !str3.contains("connect timed out"))))) {
                                            i2 = 0;
                                        }
                                        c3ma2 = c3ma;
                                    } else {
                                        c3ma2 = c3ma;
                                        i2 = 0;
                                    }
                                }
                                C3MA.A01(c3ma2, i2);
                                c57452hn = this;
                                c57452hn.A01 = i2;
                            }
                        } else if (th == null) {
                            c57452hn = this;
                            c57452hn.A00 = 0;
                            c3ma2 = c3ma;
                            C3MA.A00(c3ma2, 0);
                            c5f2A00 = C57452hn.A00(c57452hn);
                            j2 = j;
                            str2 = "free ping failure";
                            c5f2A00.A04(j2, "zbd_failed", str2);
                            if (!C18N.A1X(interfaceC90164IoA082, 36311277023595494L)) {
                            }
                        } else {
                            if (th instanceof TimeoutException) {
                                c3ma2 = c3ma;
                                i = 408;
                            } else {
                                Throwable cause2 = th;
                                while ((cause2 instanceof IOException) && !(cause2 instanceof TigonErrorException)) {
                                    cause2 = cause2.getCause();
                                }
                                if (cause2 != null) {
                                    th = cause2;
                                }
                                if (th instanceof TigonErrorException) {
                                    String str4 = ((TigonErrorException) th).tigonError.analyticsDetail;
                                    i = 408;
                                    if (!str4.startsWith("ingress timeout") && (str4.endsWith("SSL error") || str4.endsWith("(Network is unreachable)") || (!str4.contains("SSL connect timed out") && (str4.contains("StreamUnacknowledged") || !str4.contains("connect timed out"))))) {
                                        i = 0;
                                    }
                                    c3ma2 = c3ma;
                                } else {
                                    c3ma2 = c3ma;
                                    i = 0;
                                }
                            }
                            C3MA.A00(c3ma2, i);
                            c57452hn = this;
                            c57452hn.A00 = i;
                        }
                        if (C18N.A1X(interfaceC90164IoA082, 36311277023595494L)) {
                            synchronized (c3ma2) {
                                if (c3ma2.A03) {
                                    z42 = c3ma2.A02;
                                }
                            }
                            if (!z42) {
                                return;
                            }
                        } else if (c57452hn.A04.incrementAndGet() < 2) {
                            return;
                        }
                        C57452hn.A01(c3ma2, c57452hn, str, j);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
                    @Override // p000X.C4LW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        C3MA c3ma2;
                        boolean z42;
                        HttpResponse httpResponse = (HttpResponse) obj;
                        int statusCode = httpResponse.getStatusLine().getStatusCode();
                        httpResponse.getFirstHeader("location");
                        boolean z5 = z4;
                        C57452hn c57452hn = this;
                        if (z5) {
                            c57452hn.A01 = statusCode;
                            c3ma2 = c3ma;
                            C3MA.A01(c3ma2, statusCode);
                        } else {
                            c57452hn.A00 = statusCode;
                            c3ma2 = c3ma;
                            C3MA.A00(c3ma2, statusCode);
                        }
                        if (C18N.A1X(interfaceC90164IoA082, 36311277023595494L)) {
                            synchronized (c3ma2) {
                                if (c3ma2.A03) {
                                    z42 = c3ma2.A02;
                                }
                            }
                            if (!z42) {
                                return;
                            }
                        } else if (c57452hn.A04.incrementAndGet() < 2) {
                            return;
                        }
                        C57452hn.A01(c3ma2, c57452hn, str, j);
                    }
                };
                ExecutorService executorService = this.A0B;
                C1E6.A0E(c4lw, listenableFutureA08, executorService);
                C1E6.A0E(c4lw2, listenableFutureA082, executorService);
                this.A05 = str;
                num = C0RG.A00;
            }
        }
        return num;
    }
}
