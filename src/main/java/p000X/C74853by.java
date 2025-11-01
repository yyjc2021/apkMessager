package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74853by extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f335$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74853by(Object obj, Object obj2, String str, int i, int i2) {
        super(0);
        this.f335$t = i2;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = i;
        this.A03 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f335$t != 0) {
            C1T5 c1t5 = (C1T5) this.A02;
            if (C1T5.A01(c1t5).isMarkerOn(729363290, 1)) {
                C1T5.A01(c1t5).markerAnnotate(729363290, 1, "retry_message", this.A00 > 1 ? this.A03 : "");
            } else {
                ((C1T6) this.A01).A0J = this.A00 > 1 ? this.A03 : "";
            }
        } else {
            MessagingConnectionBlackoutLogger.A02((MessagingConnectionBlackoutLogger) this.A02).markerAnnotate(729356106, 1, AbstractC10760Rg.A0V("retry_message_", ((C1W0) this.A01).A00), this.A00 > 1 ? this.A03 : "");
        }
        return C0Es.A00;
    }
}
