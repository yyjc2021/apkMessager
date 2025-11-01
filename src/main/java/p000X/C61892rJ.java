package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61892rJ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f121$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61892rJ(int i, int i2, Object obj, Object obj2) {
        super(0);
        this.f121$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f121$t != 0) {
            C1T5 c1t5 = (C1T5) this.A02;
            int i = this.A00;
            if (C1T5.A01(c1t5).isMarkerOn(729363290, i)) {
                C1T6 c1t6 = (C1T6) this.A01;
                int i2 = c1t6.A00 + 1;
                c1t6.A00 = i2;
                if (i2 <= 5) {
                    C1T5.A01(c1t5).markerPoint(729363290, i, AbstractC10760Rg.A0V("act_sync_completed_", c1t6.A00));
                    QuickPerformanceLogger quickPerformanceLoggerA01 = C1T5.A01(c1t5);
                    String strA0V = AbstractC10760Rg.A0V("time_since_last_secure_noti_recv_ms_", c1t6.A00);
                    C31451Su c31451Su = (C31451Su) c1t5.A07.A00.get();
                    quickPerformanceLoggerA01.markerAnnotate(729363290, i, strA0V, c31451Su.A01 == 0 ? -1L : C273418w.A01(c31451Su.A02) - c31451Su.A01);
                }
            }
        } else {
            C1W0 c1w0 = (C1W0) this.A01;
            if (c1w0.A02 == 0) {
                MessagingConnectionBlackoutLogger.A02((MessagingConnectionBlackoutLogger) this.A02).markerPoint(729356106, this.A00, "message_send_attempt");
            }
            c1w0.A02++;
        }
        return C0Es.A00;
    }
}
