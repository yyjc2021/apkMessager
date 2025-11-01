package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.zero.zerobalance.ping.ZeroPaidPingManager;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2hq */
/* loaded from: classes2.dex */
public final class C57482hq implements InterfaceC76283et {
    public int A01;
    public int A02;
    public long A04;
    public long A06;
    public String A07;
    public C5F3 A0A;
    public C5F3 A0B;
    public final Object A0I = new Object();
    public boolean A09 = false;
    public int A00 = -1;
    public int A03 = -1;
    public boolean A08 = false;
    public long A05 = 0;
    public final ArrayList A0K = new ArrayList();
    public final ArrayList A0J = new ArrayList();
    public final Set A0N = new HashSet();
    public final Set A0L = new HashSet();
    public final ExecutorService A0O = (ExecutorService) C272118f.A01(16414);
    public final ScheduledExecutorService A0P = (ScheduledExecutorService) C272118f.A01(16427);
    public final C57412hj A0Q = (C57412hj) C272118f.A01(132696);
    public final InterfaceC17960lN A0C = (InterfaceC17960lN) C272118f.A01(131160);
    public final C57462ho A0H = (C57462ho) AbstractC272018e.A05(148496);
    public final FbSharedPreferences A0G = (FbSharedPreferences) C272118f.A01(65663);
    public final C0M4 A0D = new C271818c(115175);
    public final C0M4 A0F = new C271818c(49646);
    public final C0M4 A0E = new C271818c(148494);
    public final Set A0M = Collections.newSetFromMap(new ConcurrentHashMap());

    private String A00() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("paidResponseCode", this.A03);
            jSONObjectA15.put("paidPingTimeoutSeconds", this.A06);
            jSONObjectA15.put("maxPaidPings", this.A02);
            jSONObjectA15.put("paidResponseCodesLog", this.A0K);
            jSONObjectA15.put("freeResponseCode", this.A00);
            jSONObjectA15.put("freePingTimeoutSeconds", this.A04);
            jSONObjectA15.put("mMaxFreePings", this.A01);
            jSONObjectA15.put("freeResponseCodesLog", this.A0J);
            C1BN.A0E(FbInjector.A00());
            jSONObjectA15.put("timeoutInterval", C18N.A0B(C1CO.A08(), 36592751997355071L));
            C57422hk c57422hk = (C57422hk) AbstractC272018e.A08(FbInjector.A00(), null, 16826);
            jSONObjectA15.put("networkType", c57422hk.A02());
            jSONObjectA15.put("networkSubType", c57422hk.A01());
            return jSONObjectA15.toString();
        } catch (JSONException e) {
            return AbstractC10760Rg.A1C("Parsing Error: ", e);
        }
    }

    public static void A01(C57482hq c57482hq) {
        ListenableFuture listenableFutureA00 = c57482hq.A0Q.A00("https://mobile.facebook.com/zero/balance/pixel/");
        long j = c57482hq.A06;
        ListenableFuture listenableFutureA08 = C1E6.A08(listenableFutureA00, c57482hq.A0P, TimeUnit.SECONDS, j);
        c57482hq.A0N.add(listenableFutureA08);
        C5F3 c5f3 = c57482hq.A0B;
        C0OO.A00(c5f3);
        C1E6.A0E(c5f3, listenableFutureA08, c57482hq.A0O);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C57482hq c57482hq, int i, int i2, long j) throws JSONException {
        String str;
        C5F2 c5f2;
        synchronized (c57482hq.A0I) {
            boolean z = false;
            c57482hq.A09 = false;
            c57482hq.A08 = true;
            C1BN.A0E(FbInjector.A00());
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            if (!mobileConfigUnsafeContext.Ac4(36311277023792105L)) {
                if (i2 == 200) {
                    z = true;
                } else if (i != 200) {
                    if (mobileConfigUnsafeContext.Ac4(36311277023333346L)) {
                        ((C5F2) c57482hq.A0D.get()).A04(j, "zbd_failed_pings_timeout", c57482hq.A00());
                        return;
                    }
                    z = true;
                }
            }
            if (mobileConfigUnsafeContext.Ac4(36311277023398883L)) {
                c57482hq.A05 = c57482hq.A0C.now();
            }
            String strA00 = c57482hq.A00();
            if (z) {
                c5f2 = (C5F2) c57482hq.A0D.get();
                str = "data_balance_detected";
            } else {
                C1BN.A0F(FbInjector.A00(), null);
                str = "zero_balance_detected";
                if (C18N.A1X(C1CO.A08(), 36311277020777432L)) {
                    ((ZeroPaidPingManager) c57482hq.A0F.get()).A00(j);
                    C5F2 c5f22 = (C5F2) c57482hq.A0D.get();
                    UserFlowLogger userFlowLoggerA00 = C5F2.A00(c5f22);
                    if (!c5f22.A01) {
                        j = c5f22.A00;
                    }
                    userFlowLoggerA00.flowMarkPoint(j, "zero_balance_detected", strA00);
                    for (C57472hp c57472hp : c57482hq.A0M) {
                        String str2 = c57482hq.A07;
                        if (str2 != null) {
                            c57472hp.A00(z ? EnumC57432hl.FULL_BALANCE : EnumC57432hl.NO_BALANCE, str2);
                        }
                    }
                }
                c5f2 = (C5F2) c57482hq.A0D.get();
            }
            c5f2.A03(j, str, strA00);
            while (r4.hasNext()) {
            }
        }
    }

    public static void A03(C57482hq c57482hq, long j) {
        ListenableFuture listenableFutureA00 = c57482hq.A0Q.A00("https://m.facebook.com/zero/balance/pixel/");
        long j2 = c57482hq.A04;
        ListenableFuture listenableFutureA08 = C1E6.A08(listenableFutureA00, c57482hq.A0P, TimeUnit.SECONDS, j2);
        ((C5F2) c57482hq.A0D.get()).A02(j, "zbd_ping_fired");
        c57482hq.A0L.add(listenableFutureA08);
        C5F3 c5f3 = c57482hq.A0A;
        C0OO.A00(c5f3);
        C1E6.A0E(c5f3, listenableFutureA08, c57482hq.A0O);
    }

    @Override // p000X.InterfaceC76283et
    public synchronized void AE1() {
        if (this.A09) {
            C5F3 c5f3 = this.A0A;
            if (c5f3 != null) {
                c5f3.A02.set(true);
            }
            C5F3 c5f32 = this.A0B;
            if (c5f32 != null) {
                c5f32.A02.set(true);
            }
            Iterator it = this.A0N.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(false);
            }
            Iterator it2 = this.A0L.iterator();
            while (it2.hasNext()) {
                ((ListenableFuture) it2.next()).cancel(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0079 A[Catch: all -> 0x016b, TryCatch #0 {, blocks: (B:64:0x0006, B:66:0x0023, B:68:0x0032, B:70:0x003a, B:72:0x0042, B:74:0x004a, B:76:0x0056, B:80:0x0063, B:85:0x0079, B:87:0x0092, B:94:0x00b7, B:88:0x0095, B:89:0x0098, B:91:0x009c, B:93:0x00b5, B:96:0x00ba, B:97:0x00bd, B:99:0x00cf, B:100:0x00d7, B:102:0x0152, B:103:0x015f, B:79:0x0061), top: B:112:0x0006, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0098 A[Catch: all -> 0x016b, TryCatch #0 {, blocks: (B:64:0x0006, B:66:0x0023, B:68:0x0032, B:70:0x003a, B:72:0x0042, B:74:0x004a, B:76:0x0056, B:80:0x0063, B:85:0x0079, B:87:0x0092, B:94:0x00b7, B:88:0x0095, B:89:0x0098, B:91:0x009c, B:93:0x00b5, B:96:0x00ba, B:97:0x00bd, B:99:0x00cf, B:100:0x00d7, B:102:0x0152, B:103:0x015f, B:79:0x0061), top: B:112:0x0006, outer: #1 }] */
    @Override // p000X.InterfaceC76283et
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Integer ChD(String str, long j) {
        Integer num;
        synchronized (this.A0I) {
            FbUserSession fbUserSessionA04 = C1BN.A04(FbInjector.A00());
            boolean z = false;
            if (this.A0G.Ac7(C18N.A0T(C18O.A0N().A0B), false) || C18N.A1X(C1CO.A08(), 36311277023792105L) || str.equals("optin_fetch") || str.equals("app_foreground") || str.equals("on_login") || str.equals(AbstractC56223RyW.A00(34))) {
                z = true;
                if (z) {
                    ((C5F2) this.A0D.get()).A04(j, "zbd_failed", "ping disabled due to cool-down");
                    num = "periodic".equals(this.A07) ? C0RG.A0C : C0RG.A01;
                } else if (this.A09) {
                    ((C5F2) this.A0D.get()).A04(j, "zbd_failed", "ping disabled due to on-going ping");
                    num = "periodic".equals(this.A07) ? C0RG.A0Y : C0RG.A0N;
                } else {
                    this.A09 = true;
                    if (!C18N.A1X(C1CO.A08(), 36311277023398883L)) {
                        this.A05 = this.A0C.now();
                    }
                    this.A07 = str;
                    this.A00 = -1;
                    this.A03 = -1;
                    this.A08 = false;
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    this.A02 = C18N.A03(mobileConfigUnsafeContext, 36592751997879362L);
                    this.A01 = C18N.A03(mobileConfigUnsafeContext, 36592751997813825L);
                    this.A06 = mobileConfigUnsafeContext.AxI(36592751997944899L);
                    this.A04 = mobileConfigUnsafeContext.AxI(36592751998010436L);
                    this.A0K.clear();
                    this.A0J.clear();
                    this.A0N.clear();
                    this.A0L.clear();
                    this.A0A = new C5F3(fbUserSessionA04, this, this.A01, j, true);
                    this.A0B = new C5F3(fbUserSessionA04, this, this.A02, j, false);
                    if (C18N.A1X(C1CO.A08(), 36311277022350300L)) {
                        ((C53899QiF) this.A0E.get()).A02("smart_timeout", str);
                    }
                    A01(this);
                    A03(this, j);
                    num = C0RG.A00;
                }
            } else {
                if (this.A0C.now() - this.A05 > (this.A0H.A00() == null ? MapboxConstants.ANIMATION_DURATION : r0.mZbDisableInterval) * 1000) {
                }
                if (z) {
                }
            }
        }
        return num;
    }
}
