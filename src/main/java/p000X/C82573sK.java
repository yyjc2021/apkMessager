package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82573sK extends C0RQ implements Function0 {
    public final /* synthetic */ String $connectionFailure;
    public final /* synthetic */ String $disconnectReason;
    public final /* synthetic */ int $dnsResolutionMethod;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ String $ipAddresses;
    public final /* synthetic */ C1T2 $sessionData;
    public final /* synthetic */ String $stateChangeReason;
    public final /* synthetic */ String $stateChangeSource;
    public final /* synthetic */ C1T1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C82573sK(FbUserSession fbUserSession, C1T2 c1t2, C1T1 c1t1, String str, String str2, String str3, String str4, String str5, int i, int i2) {
        super(0);
        this.$sessionData = c1t2;
        this.this$0 = c1t1;
        this.$instanceKey = i;
        this.$stateChangeSource = str;
        this.$stateChangeReason = str2;
        this.$disconnectReason = str3;
        this.$connectionFailure = str4;
        this.$dnsResolutionMethod = i2;
        this.$ipAddresses = str5;
        this.$fbUserSession = fbUserSession;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.$sessionData.A07 = false;
        if (C1T1.A05(this.this$0, this.$instanceKey)) {
            if (this.$sessionData.A00 <= 5) {
                C1T1.A00(this.this$0).markerPoint(729351308, this.$instanceKey, AbstractC10760Rg.A0V("disconnected_", this.$sessionData.A00));
                if (this.$stateChangeSource != null) {
                    C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, AbstractC10760Rg.A0V(C18M.A00(1234), this.$sessionData.A00), this.$stateChangeSource);
                }
                if (this.$stateChangeReason != null) {
                    C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, AbstractC10760Rg.A0V(C18M.A00(1233), this.$sessionData.A00), this.$stateChangeReason);
                }
                C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, AbstractC10760Rg.A0V("disconnect_reason_", this.$sessionData.A00), this.$disconnectReason);
                if (this.$connectionFailure != null) {
                    C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, AbstractC10760Rg.A0V(C18M.A00(1180), this.$sessionData.A00), this.$connectionFailure);
                }
                if (this.$instanceKey == 1) {
                    C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, AbstractC10760Rg.A0V("disconnected_dns_resolution_method", this.$sessionData.A00), this.$dnsResolutionMethod);
                    C1T1 c1t1 = this.this$0;
                    if (c1t1.A0H) {
                        C1T1.A00(c1t1).markerAnnotate(729351308, this.$instanceKey, AbstractC10760Rg.A0V("disconnected_ip_addresses", this.$sessionData.A00), this.$ipAddresses);
                    }
                }
            }
            C1T2 c1t2 = this.$sessionData;
            int i = c1t2.A00 + 1;
            c1t2.A00 = i;
            long j = i;
            C1T1 c1t12 = this.this$0;
            if (j > c1t12.A02) {
                int i2 = this.$instanceKey;
                C1T1.A00(c1t12).markerAnnotate(729351308, i2, C18M.A00(410), "exceed_connectivity_limit");
                C1T1.A02(c1t2, c1t12, i2);
                C1T1.A00(c1t12).markerEnd(729351308, i2, (short) 3);
                c1t2.A00 = 1;
                c1t2.A01 = 0;
                c1t2.A05 = null;
                c1t2.A06 = null;
            }
        }
        return C0Es.A00;
    }
}
