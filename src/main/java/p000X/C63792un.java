package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63792un extends C0RQ implements Function0 {
    public final /* synthetic */ String $connectReason;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C1T0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63792un(FbUserSession fbUserSession, C1T0 c1t0, String str) {
        super(0);
        this.this$0 = c1t0;
        this.$connectReason = str;
        this.$fbUserSession = fbUserSession;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        QuickPerformanceLogger quickPerformanceLoggerA00;
        String str;
        C1T0 c1t0 = this.this$0;
        int i = c1t0.A00 + 1;
        c1t0.A00 = i;
        QuickPerformanceLogger quickPerformanceLoggerA002 = C1T0.A00(c1t0);
        if (i > 20) {
            quickPerformanceLoggerA002.markerAnnotate(729359070, "last_reconnect_reason", this.$connectReason);
            C1T0.A02(this.this$0, (short) 3);
        } else {
            quickPerformanceLoggerA002.markerPoint(729359070, AbstractC10760Rg.A0i("connection_", "_start", this.this$0.A00));
            C1T0 c1t02 = this.this$0;
            int i2 = c1t02.A00;
            if (i2 == 1) {
                quickPerformanceLoggerA00 = C1T0.A00(c1t02);
                str = "first_connect_reason";
            } else if (i2 == 2) {
                quickPerformanceLoggerA00 = C1T0.A00(c1t02);
                str = "first_reconnect_reason";
            }
            quickPerformanceLoggerA00.markerAnnotate(729359070, str, this.$connectReason);
        }
        return C0Es.A00;
    }
}
