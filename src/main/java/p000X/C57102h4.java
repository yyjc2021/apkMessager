package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57102h4 extends C0RQ implements Function0 {
    public final /* synthetic */ int $connectionId;
    public final /* synthetic */ int $dnsResolutionMethod;
    public final /* synthetic */ String $ipAddresses;
    public final /* synthetic */ int $markerInstanceKey;
    public final /* synthetic */ C1W0 $sessionData;
    public final /* synthetic */ int $sessionInstanceKey;
    public final /* synthetic */ String $winnerStreamIpAddress;
    public final /* synthetic */ int $winnerStreamPort;
    public final /* synthetic */ MessagingConnectionBlackoutLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57102h4(C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, String str2, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.this$0 = messagingConnectionBlackoutLogger;
        this.$markerInstanceKey = i;
        this.$sessionInstanceKey = i2;
        this.$sessionData = c1w0;
        this.$connectionId = i3;
        this.$winnerStreamIpAddress = str;
        this.$winnerStreamPort = i4;
        this.$dnsResolutionMethod = i5;
        this.$ipAddresses = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerPoint(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connected"));
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connected_time_since_app_launch_ms"), ((C1GO) C273418w.A0D(this.this$0.A05)).A09());
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_time_for_success_connection_sec"), (C273418w.A01(this.this$0.A0A) - this.$sessionData.A07) / 1000);
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connection_attempts_for_success_connection"), this.$sessionData.A00);
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connectivity_change_count"), this.$sessionData.A01);
        MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_network_prop_change_count"), this.$sessionData.A03);
        if (this.$sessionInstanceKey == 2) {
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connection_id"), this.$connectionId);
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_winner_stream_ip_address"), this.$winnerStreamIpAddress);
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_winner_stream_port"), this.$winnerStreamPort);
            MessagingConnectionBlackoutLogger.A02(this.this$0).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connected_dns_resolution_method"), this.$dnsResolutionMethod);
            MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.this$0;
            if (messagingConnectionBlackoutLogger.A0J) {
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, this.$markerInstanceKey, AbstractC10760Rg.A0Z(MessagingConnectionBlackoutLogger.A03(this.$sessionInstanceKey), "_connected_ip_addresses"), this.$ipAddresses);
            }
        }
        return C0Es.A00;
    }
}
