package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110735Hg extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $connectedStatus;
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ String $networkType;
    public final /* synthetic */ C1W0 $sessionData;
    public final /* synthetic */ MessagingConnectionBlackoutLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C110735Hg(C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, int i, boolean z) {
        super(0);
        this.$sessionData = c1w0;
        this.this$0 = messagingConnectionBlackoutLogger;
        this.$connectedStatus = z;
        this.$networkType = str;
        this.$instanceKey = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1W0 c1w0 = this.$sessionData;
        int i = c1w0.A01 + 1;
        c1w0.A01 = i;
        if (i <= 5) {
            QuickPerformanceLogger quickPerformanceLoggerA02 = MessagingConnectionBlackoutLogger.A02(this.this$0);
            int i2 = this.$instanceKey;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("network_");
            sbA0k.append(this.$connectedStatus ? "connected" : "disconnected");
            sbA0k.append('_');
            quickPerformanceLoggerA02.markerPoint(729356106, i2, AbstractC93734aB.A1A(sbA0k, this.$sessionData.A01));
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$instanceKey, AbstractC10760Rg.A0V("network_state_", this.$sessionData.A01), this.$connectedStatus);
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$instanceKey, AbstractC10760Rg.A0V("network_type_", this.$sessionData.A01), MessagingConnectionBlackoutLogger.A00(this.this$0).A0H());
        }
        return C0Es.A00;
    }
}
