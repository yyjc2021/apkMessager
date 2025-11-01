package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57092h3 extends C0RQ implements Function0 {
    public final /* synthetic */ int $connectionId;
    public final /* synthetic */ int $dnsResolutionMethod;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $ipAddresses;
    public final /* synthetic */ C1W0 $sessionData;
    public final /* synthetic */ int $sessionInstanceKey;
    public final /* synthetic */ String $winnerStreamIpAddress;
    public final /* synthetic */ int $winnerStreamPort;
    public final /* synthetic */ MessagingConnectionBlackoutLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57092h3(FbUserSession fbUserSession, C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, String str2, int i, int i2, int i3, int i4) {
        super(0);
        this.$sessionData = c1w0;
        this.$winnerStreamIpAddress = str;
        this.$winnerStreamPort = i;
        this.$dnsResolutionMethod = i2;
        this.$ipAddresses = str2;
        this.this$0 = messagingConnectionBlackoutLogger;
        this.$sessionInstanceKey = i3;
        this.$connectionId = i4;
        this.$fbUserSession = fbUserSession;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1W0 c1w0 = this.$sessionData;
        c1w0.A0G = this.$winnerStreamIpAddress;
        c1w0.A06 = this.$winnerStreamPort;
        c1w0.A0D = this.$ipAddresses;
        c1w0.A0E = MessagingConnectionBlackoutLogger.A00(this.this$0).A0H();
        this.$sessionData.A0F = "connected";
        Iterator it = this.this$0.A0I.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.this$0;
            int i = this.$sessionInstanceKey;
            C1W0 c1w02 = this.$sessionData;
            int i2 = this.$connectionId;
            MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C57102h4(c1w02, messagingConnectionBlackoutLogger, this.$winnerStreamIpAddress, this.$ipAddresses, iIntValue, i, i2, this.$winnerStreamPort, this.$dnsResolutionMethod), iIntValue);
        }
        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger2 = this.this$0;
        if (MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).isMarkerOn(729356106, this.$sessionInstanceKey)) {
            MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger3 = this.this$0;
            FbUserSession fbUserSession = this.$fbUserSession;
            int i3 = this.$sessionInstanceKey;
            MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger3, new C43756Kke(i3, 0, fbUserSession, messagingConnectionBlackoutLogger3, this.$sessionData), i3);
        }
        this.$sessionData.A07 = 0L;
        return C0Es.A00;
    }
}
