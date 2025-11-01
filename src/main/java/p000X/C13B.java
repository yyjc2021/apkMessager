package p000X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* renamed from: X.13B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C13B implements Runnable {
    public static final String __redex_internal_original_name = "FbnsConnectionManager$CallbackHandler$2";
    public final /* synthetic */ C13H A00;
    public final /* synthetic */ C260913t A01;

    public C13B(C13H c13h, C260913t c260913t) {
        this.A00 = c13h;
        this.A01 = c260913t;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021f A[Catch: all -> 0x0224, TRY_LEAVE, TryCatch #1 {, blocks: (B:70:0x01eb, B:72:0x01f5, B:73:0x0200, B:74:0x020c, B:78:0x021f, B:76:0x0211), top: B:93:0x01eb }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
        List listEmptyList;
        C13H c13h;
        String str;
        String str2;
        Throwable th;
        String string;
        C13H c13h2 = this.A00;
        C13J c13j = c13h2.A02;
        boolean z = c13h2.A01;
        if (!z) {
            C13H.A00(c13h2);
        }
        C14F c14f = c13j.A12;
        C14F c14f2 = c13h2.A00;
        if (c14f == c14f2) {
            C260913t c260913t = this.A01;
            C11L c11l = c260913t.A02;
            boolean zDHQ = c11l.A04() ? c13j.A0J.DHQ((C0DL) c11l.A03()) : false;
            if (!C0G4.A02(c13j.A0e)) {
                C11L c11l2 = c260913t.A03;
                if (c11l2.A04()) {
                    zDHQ |= c13j.A0S.DHR((InterfaceC258112r) c11l2.A03());
                }
            }
            String str3 = c13j.A0e;
            C0G4.A02(str3);
            C11L c11l3 = c13j.A07;
            if (c11l3.A04() && C0G4.A02(str3)) {
                C11K c11k = (C11K) c11l3.A03();
                boolean z2 = false;
                C11T c11tA00 = AbstractC07930Cw.A00(c11k.A00, c11k.A01, C0RG.A0N);
                C24750yX.A0G(c11tA00, 0);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                C07920Cv c07920Cv = (C07920Cv) c11tA00;
                atomicBoolean.set(c07920Cv.contains("gateway_type"));
                countDownLatch.countDown();
                try {
                    AnonymousClass002.A0I(countDownLatch);
                } catch (InterruptedException unused) {
                }
                if (atomicBoolean.get()) {
                    AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    boolean zEquals = "MQTT".equals(c07920Cv.getString("gateway_type", ""));
                    boolean z3 = !zEquals;
                    if (!zEquals) {
                        C11S c11sAQE = c11tA00.AQE();
                        c11sAQE.CkG("gateway_type", "MQTT");
                        c11sAQE.AGz();
                    }
                    atomicBoolean2.set(z3);
                    countDownLatch2.countDown();
                    try {
                        AnonymousClass002.A0I(countDownLatch2);
                    } catch (InterruptedException unused2) {
                    }
                    z2 = atomicBoolean2.get();
                } else {
                    C11S c11sAQE2 = c11tA00.AQE();
                    c11sAQE2.CkG("gateway_type", "MQTT");
                    c11sAQE2.AGz();
                }
                zDHQ |= z2;
            }
            if (zDHQ) {
                c13j.A0N.Byw();
            } else if (C0G4.A02(c13j.A0e)) {
                C0KY c0ky = c13j.A0S;
                if (!C11I.A00(c13j.A05)) {
                    boolean z4 = c13j.A0t;
                    c0ky.D0O(new C13A(this), z4);
                }
            }
            if (!z) {
                c13j.A0F();
            }
            c13j.A0C();
            C255811u c255811u = c13j.A0E;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c13j.A0j.get();
            AnonymousClass121 anonymousClass121 = (AnonymousClass121) c255811u.A05(AnonymousClass122.class);
            AnonymousClass121.A00(EnumC256311z.A04, anonymousClass121);
            ((AtomicLong) anonymousClass121.A01(EnumC256311z.A02)).set(jElapsedRealtime);
            c255811u.A06.A03.set(SystemClock.elapsedRealtime());
            C0E5 c0e5 = C0E5.A03;
            c0e5.A00(true);
            c0e5.A00(false);
            List list = c255811u.A09.A01;
            synchronized (list) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC09490Kz) it.next()).CGB();
                }
            }
            if (c13j.A08.A00) {
                C255811u c255811u2 = c13j.A0E;
                try {
                    string = AbstractC255611s.A00(c255811u2.A06.A00(true), (AnonymousClass122) c255811u2.A05(AnonymousClass122.class), (AnonymousClass124) c255811u2.A05(AnonymousClass124.class), C255811u.A00(c255811u2), null, null, null, (C12C) c255811u2.A05(C12C.class), false, false).toString();
                } catch (JSONException e) {
                    AbstractC19000nL.A04("MqttHealthStats", "Failed to export MQTT health stats to JSON", e);
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    try {
                        c13j.A0L(C0RG.A01, "/mqtt_health_stats", string);
                    } catch (C14W unused3) {
                    }
                }
            }
            ((AnonymousClass121) c13j.A0E.A05(AnonymousClass122.class)).A03(EnumC256311z.A05, null);
            if (!z) {
                c13j.A0N.BxX();
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            C15N c15n = c13j.A0W;
            long j = jElapsedRealtime2 - c15n.A01;
            C255211o c255211o = c13j.A0D;
            HashMap mapA01 = C10W.A01(TraceFieldType.RetryCount, String.valueOf(c15n.A00), "retry_duration_ms", String.valueOf(j));
            c255211o.A0H("mqtt_connection_retries", mapA01);
            InterfaceC09660Lx interfaceC09660Lx = c255211o.A06;
            if (interfaceC09660Lx != null) {
                interfaceC09660Lx.Beu("mqtt_connection_retries", mapA01);
            }
            c13j.A0u = false;
            synchronized (c14f2) {
                listEmptyList = c14f2.A0M;
                if (c14f2.A0P.incrementAndGet() > 1) {
                    c13h = c14f2.A0c;
                    str = "Mqtt Unknown Exception";
                    str2 = "getAndResetConnectMessage being called twice";
                    th = new Throwable();
                } else {
                    if (listEmptyList == null) {
                        c13h = c14f2.A0c;
                        str = "Mqtt Unknown Exception";
                        str2 = "connectMessage is null";
                        th = new Throwable();
                    }
                    c14f2.A0M = null;
                    if (listEmptyList == null) {
                        listEmptyList = Collections.emptyList();
                    }
                }
                c13h.A02.A06.post(new C13G(c13h, str, str2, th));
                c14f2.A0M = null;
                if (listEmptyList == null) {
                }
            }
            c13j.A0V(listEmptyList);
            c13j.A0W(Collections.emptyList());
            c13j.A03 = SystemClock.elapsedRealtime();
            c13j.A0k = false;
        }
    }
}
