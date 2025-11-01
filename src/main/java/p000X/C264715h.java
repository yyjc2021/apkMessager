package p000X;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.15h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C264715h {
    public long A00;
    public C10V A01;
    public C11T A02;
    public RealtimeSinceBootClock A03;
    public C0EH A04;
    public C256712d A05;
    public AnonymousClass162 A06;
    public String A07;

    public void A00(Integer num, String str) {
        HashMap mapA01 = C10W.A01("event_type", num.intValue() != 0 ? "UNEXPECTED_TOPIC" : "JSON_PARSE_ERROR");
        if (!TextUtils.isEmpty(str)) {
            mapA01.put("event_extra_info", str);
        }
        String str2 = this.A07;
        String string = this.A04.A03;
        if (string == null) {
            string = Locale.getDefault().toString();
        }
        C10U c10u = new C10U("fbns_service_event", str2, string, Build.MODEL, Build.MANUFACTURER);
        c10u.A04(mapA01);
        this.A01.Cqe(c10u);
    }

    public void A01(String str, String str2, String str3, Map map, long j, long j2, boolean z, boolean z2) {
        Map mapA0w = map;
        FbnsServiceDelegate fbnsServiceDelegate = FbnsServiceDelegate.A0E;
        C11T c11t = this.A02;
        String str4 = C0Q7.A02.mPrefKey;
        C24750yX.A0G(str4, 0);
        boolean z3 = ((C07920Cv) c11t).getBoolean(str4, false);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = jElapsedRealtime - this.A00;
        long j4 = jElapsedRealtime - j;
        C256712d c256712d = this.A05;
        long jA00 = jElapsedRealtime - C256712d.A00(c256712d);
        long j5 = jElapsedRealtime - j2;
        if (j2 < 0) {
            j5 = 0;
        }
        if (map == null) {
            mapA0w = AnonymousClass001.A0w();
        }
        mapA0w.put("prev_running", String.valueOf(z));
        mapA0w.put("nsid", Long.toString(C256712d.A00(c256712d)));
        String str5 = this.A07;
        String string = this.A04.A03;
        if (string == null) {
            string = Locale.getDefault().toString();
        }
        C16Q c16q = new C16Q("fbns_push_service_lifecycle", str5, string, Build.MODEL, Build.MANUFACTURER);
        c16q.A07 = str;
        c16q.A06 = str2;
        c16q.A05 = str3;
        c16q.A00 = jElapsedRealtime;
        c16q.A04 = j3;
        c16q.A01 = j4;
        c16q.A02 = jA00;
        c16q.A03 = j5;
        c16q.A09 = z2;
        c16q.A08 = z3;
        c16q.A04(mapA0w);
        c16q.toString();
        this.A01.Cqe(c16q);
    }
}
