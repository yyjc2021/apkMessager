package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2gy */
/* loaded from: classes2.dex */
public final class C57042gy extends C0RQ implements Function0 {
    public final /* synthetic */ String $connectFailReason;
    public final /* synthetic */ String $disconnectReason;
    public final /* synthetic */ int $dnsResolutionMethod;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $ipAddresses;
    public final /* synthetic */ int $markerInstanceKey;
    public final /* synthetic */ C1W0 $sessionData;
    public final /* synthetic */ int $sessionInstanceKey;
    public final /* synthetic */ String $startReason;
    public final /* synthetic */ String $stateChangeReason;
    public final /* synthetic */ String $stateChangeSource;
    public final /* synthetic */ MessagingConnectionBlackoutLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57042gy(FbUserSession fbUserSession, C1W0 c1w0, MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3) {
        super(0);
        this.this$0 = messagingConnectionBlackoutLogger;
        this.$markerInstanceKey = i;
        this.$sessionInstanceKey = i2;
        this.$fbUserSession = fbUserSession;
        this.$sessionData = c1w0;
        this.$startReason = str;
        this.$stateChangeSource = str2;
        this.$stateChangeReason = str3;
        this.$disconnectReason = str4;
        this.$connectFailReason = str5;
        this.$dnsResolutionMethod = i3;
        this.$ipAddresses = str6;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.this$0;
        if (!MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).isMarkerOn(729356106, this.$markerInstanceKey)) {
            int i = this.$markerInstanceKey;
            int i2 = this.$sessionInstanceKey;
            if (i == i2) {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger2 = this.this$0;
                FbUserSession fbUserSession = this.$fbUserSession;
                MessagingConnectionBlackoutLogger.A07(messagingConnectionBlackoutLogger2, new C62062ra(messagingConnectionBlackoutLogger2, this.$sessionData, fbUserSession, this.$startReason, this.$stateChangeSource, this.$stateChangeReason, this.$disconnectReason, this.$connectFailReason, this.$ipAddresses, i2, this.$dnsResolutionMethod, 1));
            } else {
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger3 = this.this$0;
                if (MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger3).isMarkerOn(729356106, this.$markerInstanceKey)) {
                    C1W0 c1w0 = this.$sessionData;
                    if (c1w0.A00 <= 5) {
                        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger4 = this.this$0;
                        int i3 = this.$markerInstanceKey;
                        int i4 = this.$sessionInstanceKey;
                        String str = this.$stateChangeSource;
                        String str2 = this.$stateChangeReason;
                        MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger4, new C74873c0(c1w0, messagingConnectionBlackoutLogger4, this.$disconnectReason, this.$connectFailReason, str, str2, this.$ipAddresses, i3, i4, this.$dnsResolutionMethod), i3);
                    }
                }
            }
        }
        return C0Es.A00;
    }
}
