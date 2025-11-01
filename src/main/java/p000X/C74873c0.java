package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3c0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74873c0 extends C0RQ implements Function0 {
    public final /* synthetic */ String $connectFailReason;
    public final /* synthetic */ String $disconnectReason;
    public final /* synthetic */ int $dnsResolutionMethod;
    public final /* synthetic */ String $ipAddresses;
    public final /* synthetic */ int $markerInstanceKey;
    public final /* synthetic */ C1W0 $sessionData;
    public final /* synthetic */ int $sessionInstanceKey;
    public final /* synthetic */ String $stateChangeReason;
    public final /* synthetic */ String $stateChangeSource;
    public final /* synthetic */ MessagingConnectionBlackoutLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74873c0(C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        super(0);
        this.this$0 = messagingConnectionBlackoutLogger;
        this.$markerInstanceKey = i;
        this.$sessionInstanceKey = i2;
        this.$sessionData = c1w0;
        this.$disconnectReason = str;
        this.$connectFailReason = str2;
        this.$stateChangeSource = str3;
        this.$stateChangeReason = str4;
        this.$dnsResolutionMethod = i3;
        this.$ipAddresses = str5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerPoint(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_disconnected_", this.$sessionData.A00));
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_disconnect_reason_", this.$sessionData.A00), this.$disconnectReason);
        if (this.$connectFailReason != null) {
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connect_fail_reason_", this.$sessionData.A00), this.$connectFailReason);
        }
        if (this.$stateChangeSource != null) {
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_disconnect_change_source_", this.$sessionData.A00), this.$stateChangeSource);
        }
        if (this.$stateChangeReason != null) {
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_disconnect_change_reason_", this.$sessionData.A00), this.$stateChangeReason);
        }
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_disconnected_dns_resolution_method_", this.$sessionData.A00), this.$dnsResolutionMethod);
        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.this$0;
        if (messagingConnectionBlackoutLogger.A0J) {
            MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0h(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_disconnected_ip_addresses_", this.$sessionData.A00), this.$ipAddresses);
        }
        return C0Es.A00;
    }
}
