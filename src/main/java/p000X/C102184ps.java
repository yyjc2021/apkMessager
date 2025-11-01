package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.4ps */
/* loaded from: classes4.dex */
public final class C102184ps {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A03;
    public final Map A05;
    public final Map A07;
    public final Set A08;
    public final C273418w A09 = C273518x.A00(16494);
    public final C273418w A04 = C273318u.A00(66914);
    public final C273418w A02 = C273518x.A00(67425);
    public final Map A06 = new HashMap();

    public C102184ps() {
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.A08 = setNewSetFromMap;
        this.A05 = new ConcurrentHashMap();
        this.A07 = new ConcurrentHashMap();
        this.A03 = C273318u.A00(67342);
        this.A01 = C273518x.A00(67031);
        this.A00 = C273518x.A00(83233);
    }

    public static final QuickPerformanceLogger A00(C102184ps c102184ps) {
        return (QuickPerformanceLogger) c102184ps.A09.A00.get();
    }

    public static final void A01(C102184ps c102184ps, ThreadKey threadKey, String str, String str2, int i, long j) {
        String string;
        C2M9 c2m9;
        int iHashCode = str.hashCode();
        A00(c102184ps).markerStart(i, iHashCode);
        A00(c102184ps).markerAnnotate(i, iHashCode, "send_type", str2);
        if (threadKey == null || (c2m9 = threadKey.A06) == null || (string = c2m9.toString()) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (j != 0) {
            A00(c102184ps).markerAnnotate(i, iHashCode, "group_id", String.valueOf(j));
            string = C2M9.A09.toString();
        }
        A00(c102184ps).markerAnnotate(i, iHashCode, "thread_type", string);
    }

    public static final void A02(C102184ps c102184ps, ThreadKey threadKey, String str, String str2, String str3, int i, int i2, int i3, long j, long j2, long j3, boolean z) {
        String string;
        C2M9 c2m9;
        ((C29321Iv) C273418w.A0D(c102184ps.A01)).A04(5505076);
        int iHashCode = str.hashCode();
        A00(c102184ps).markerStart(i, iHashCode);
        A00(c102184ps).markerAnnotate(i, iHashCode, "send_type", str2);
        A00(c102184ps).markerAnnotate(i, iHashCode, "send_trigger", str3);
        A00(c102184ps).markerAnnotate(i, iHashCode, "media_file_size_bytes", j3);
        A00(c102184ps).markerAnnotate(i, iHashCode, "media_file_number", i3);
        A00(c102184ps).markerAnnotate(i, iHashCode, "is_legacy_ui", true);
        A00(c102184ps).markerAnnotate(i, iHashCode, "is_chathead", String.valueOf(z));
        if (threadKey == null || (c2m9 = threadKey.A06) == null || (string = c2m9.toString()) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (j != 0) {
            A00(c102184ps).markerAnnotate(i, iHashCode, "group_id", String.valueOf(j));
            string = C2M9.A09.toString();
        }
        if (threadKey != null && threadKey.A1C()) {
            A00(c102184ps).markerAnnotate(i, iHashCode, "group_size", i2);
            if (C18N.A1X(C1CO.A08(), 36323990121305178L)) {
                A00(c102184ps).markerAnnotate(i, iHashCode, "consistent_thread_fbid", j2);
            }
        }
        A00(c102184ps).markerAnnotate(i, iHashCode, "thread_type", string);
        C8Ud.A00(threadKey, A00(c102184ps), i, iHashCode);
        C0M4 c0m4 = c102184ps.A00.A00;
        if (c0m4.get() != null) {
            A00(c102184ps).markerAnnotate(i, iHashCode, "chatd_connection_status", ((C31461Sv) C273418w.A0D(((C141056il) c0m4.get()).A01)).A03());
            A00(c102184ps).markerAnnotate(i, iHashCode, "mqtt_connection_status", ((C141056il) c0m4.get()).A00());
            A00(c102184ps).markerAnnotate(i, iHashCode, "network_state_is_connected", String.valueOf(FbNetworkManager.A07(((C141056il) c0m4.get()).A00.A00)));
        }
    }

    public static final void A03(C102184ps c102184ps, String str) {
        int iHashCode = str.hashCode();
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(c102184ps);
        C0M4 c0m4 = c102184ps.A03.A00;
        c0m4.get();
        Map map = C102424qM.A00;
        C24750yX.A0G(map, 1);
        Integer numValueOf = Integer.valueOf(iHashCode);
        Number number = (Number) map.get(numValueOf);
        quickPerformanceLoggerA00.markerAnnotate(5505076, iHashCode, "render_message_list_count", number != null ? number.intValue() : 0);
        if (A04(c102184ps, str)) {
            QuickPerformanceLogger quickPerformanceLoggerA002 = A00(c102184ps);
            c0m4.get();
            quickPerformanceLoggerA002.markerAnnotate(231283540, iHashCode, "render_message_list_count", C18P.A03(C18N.A0m(numValueOf, map)));
        }
    }

    public static final boolean A04(C102184ps c102184ps, String str) {
        return c102184ps.A05.get(str) != null;
    }

    @NeverInline
    public final void A05(String str, String str2) {
        C24750yX.A0G(str2, 1);
        if (str != null) {
            QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
            int iHashCode = str.hashCode();
            quickPerformanceLoggerA00.markerPoint(5505076, iHashCode, str2);
            if (A04(this, str)) {
                A00(this).markerPoint(231283540, iHashCode, str2);
            }
        }
    }
}
