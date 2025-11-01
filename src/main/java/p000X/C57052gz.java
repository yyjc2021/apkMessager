package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57052gz extends C0RQ implements Function0 {
    public final /* synthetic */ int $markerInstanceKey;
    public final /* synthetic */ String $reason;
    public final /* synthetic */ C1W0 $sessionData;
    public final /* synthetic */ int $sessionInstanceKey;
    public final /* synthetic */ String $stateChangeReason;
    public final /* synthetic */ String $stateChangeSource;
    public final /* synthetic */ MessagingConnectionBlackoutLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57052gz(C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, String str2, String str3, int i, int i2) {
        super(0);
        this.$sessionData = c1w0;
        this.this$0 = messagingConnectionBlackoutLogger;
        this.$markerInstanceKey = i;
        this.$sessionInstanceKey = i2;
        this.$reason = str;
        this.$stateChangeSource = str2;
        this.$stateChangeReason = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$sessionData.A00 <= 5) {
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerPoint(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_started_", this.$sessionData.A00));
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_start_reason_", this.$sessionData.A00), this.$reason);
            if (this.$stateChangeSource != null) {
                MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_new_connect_change_source_", this.$sessionData.A00), this.$stateChangeSource);
            }
            if (this.$stateChangeReason != null) {
                MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_new_connect_change_reason_", this.$sessionData.A00), this.$stateChangeReason);
            }
        }
        return C0Es.A00;
    }
}
