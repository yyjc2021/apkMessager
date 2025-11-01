package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes9.dex */
public final class NLY {
    public int A00;
    public long A01;
    public C61402qR A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public Object A07;
    public ArrayList A08;
    public ArrayList A09;
    public boolean A0A;

    public static C61402qR A00(NLY nly) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        HttpGet httpGet = new HttpGet(mobileConfigUnsafeContext.BGD(36874226974392641L));
        httpGet.setHeader("User-Agent", AbstractC93724aA.A00(676));
        C2q2 c2q2A00 = C61402qR.A00("zbdPaidPingRequest", new C50271OJi(nly), httpGet);
        c2q2A00.A07 = RequestPriority.A00;
        if (((InterfaceC76493fQ) nly.A06.get()).D7e()) {
            c2q2A00.A00 = C18N.A03(mobileConfigUnsafeContext, 36592751997355071L) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        }
        return c2q2A00.A00();
    }

    public static void A01(FbUserSession fbUserSession, NLY nly) {
        synchronized (nly.A07) {
            if (!nly.A0A && nly.A00 < C18N.A0B(C1CO.A08(), 36592751997617216L)) {
                ((ScheduledExecutorService) nly.A04.get()).schedule(new OCS(fbUserSession, nly), 0L, TimeUnit.MILLISECONDS);
            }
        }
    }

    public static void A02(FbUserSession fbUserSession, NLY nly, Integer num) {
        Integer numValueOf;
        synchronized (nly.A07) {
            nly.A09.add(num);
            ArrayList arrayList = nly.A08;
            C61402qR c61402qR = nly.A02;
            if (c61402qR == null) {
                numValueOf = null;
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis() - c61402qR.A04;
                if (jUptimeMillis < 0) {
                    jUptimeMillis = 0;
                }
                numValueOf = Integer.valueOf((int) jUptimeMillis);
            }
            arrayList.add(numValueOf);
            C0M4 c0m4 = nly.A05;
            C5F2 c5f2 = (C5F2) c0m4.get();
            long j = nly.A01;
            c5f2.A02(j, "paid_ping_response_individual");
            if (num.intValue() == 200) {
                C5F2 c5f22 = (C5F2) c0m4.get();
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("paid_response_codes", nly.A09.toString());
                mapA0w.put("paid_response_times", nly.A08.toString());
                c5f22.A03(j, "paid_ping_run_detected_success", AbstractC44811L6q.A0j(mapA0w));
            } else if (nly.A00 >= C18N.A0B(C1CO.A08(), 36592751997617216L)) {
                C5F2 c5f23 = (C5F2) c0m4.get();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("paid_response_codes", nly.A09.toString());
                mapA0w2.put("paid_response_times", nly.A08.toString());
                c5f23.A03(j, "paid_ping_run_detected_failed", AbstractC44811L6q.A0j(mapA0w2));
            } else {
                A01(fbUserSession, nly);
            }
        }
    }

    public void A03() {
        synchronized (this.A07) {
            if (!this.A0A) {
                this.A0A = true;
                ((C5F2) this.A05.get()).A05(C18M.A00(1980), this.A01);
                if (this.A02 != null) {
                    ((C60192oE) this.A03.get()).A02(this.A02);
                }
            }
        }
    }
}
