package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41991sf extends C0RQ implements Function0 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ String $reason;
    public final /* synthetic */ C1T6 $sessionData;
    public final /* synthetic */ String $stateChangeReason;
    public final /* synthetic */ String $stateChangeSource;
    public final /* synthetic */ C1T5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C41991sf(FbUserSession fbUserSession, C1T6 c1t6, C1T5 c1t5, String str, String str2, String str3, int i) {
        super(0);
        this.$sessionData = c1t6;
        this.this$0 = c1t5;
        this.$instanceKey = i;
        this.$reason = str;
        this.$stateChangeSource = str2;
        this.$stateChangeReason = str3;
        this.$fbUserSession = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0202  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA01;
        int i2;
        String str;
        this.$sessionData.A01++;
        if (!C1T5.A01(this.this$0).isMarkerOn(729363290, this.$instanceKey)) {
            C1T5.A01(this.this$0).markerStart(729363290, this.$instanceKey, false);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "pre_start_sequence_step_count", this.$sessionData.A07);
            C1T5.A07(this.$sessionData);
            this.$sessionData.A07++;
            C1T5.A01(this.this$0).markerPoint(729363290, this.$instanceKey, AbstractC10760Rg.A0V("connecting_", this.$sessionData.A07));
            i = this.$instanceKey;
            String str2 = "transport";
            if (i != 1) {
                quickPerformanceLoggerA01 = C1T5.A01(this.this$0);
                i2 = this.$instanceKey;
                str = "mqtt";
            } else if (i == 2) {
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "transport", DGWRegionHintManager.SERVICE_KEY_CHATD);
                quickPerformanceLoggerA01 = C1T5.A01(this.this$0);
                i2 = this.$instanceKey;
                str = ((AbstractC63262tc) this.this$0.A01.A00.get()).A01;
                str2 = "last_dns_query_hostname";
            } else {
                if (i == 3) {
                    quickPerformanceLoggerA01 = C1T5.A01(this.this$0);
                    i2 = this.$instanceKey;
                    str = "dgw";
                }
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "instrumentation_version", "6");
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "start_reason", this.$reason);
                if (this.$sessionData.A0E != null) {
                    C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "kick_caller", this.$sessionData.A0E);
                }
                if (this.$stateChangeSource != null) {
                    C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "connect_change_source", this.$stateChangeSource);
                }
                if (this.$stateChangeReason != null) {
                    C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "connect_change_reason", this.$stateChangeReason);
                }
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "is_xplat_mqtt_v2", true);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "connection_count", this.$sessionData.A01);
                if (this.$sessionData.A0J != null) {
                    C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "retry_message", this.$sessionData.A0J);
                }
                C56902gk.A00.A02(this.$fbUserSession, (C1GO) this.this$0.A02.A00.get(), (FbNetworkManager) this.this$0.A05.A00.get(), C1T5.A01(this.this$0), 729363290, this.$instanceKey);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_disconnect_reason", this.$sessionData.A0G);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_fail_reason", this.$sessionData.A0H);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_connect_fail_reason", this.$sessionData.A0F);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_sequence_state", this.$sessionData.A0I);
                long j = C0E5.A03.A00;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "client_time_s", jCurrentTimeMillis / 1000);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "last_active_time_gap_s", j > 0 ? (jCurrentTimeMillis - j) / 1000 : 0L);
            }
            quickPerformanceLoggerA01.markerAnnotate(729363290, i2, str2, str);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "instrumentation_version", "6");
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "start_reason", this.$reason);
            if (this.$sessionData.A0E != null) {
            }
            if (this.$stateChangeSource != null) {
            }
            if (this.$stateChangeReason != null) {
            }
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "is_xplat_mqtt_v2", true);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "connection_count", this.$sessionData.A01);
            if (this.$sessionData.A0J != null) {
            }
            C56902gk.A00.A02(this.$fbUserSession, (C1GO) this.this$0.A02.A00.get(), (FbNetworkManager) this.this$0.A05.A00.get(), C1T5.A01(this.this$0), 729363290, this.$instanceKey);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_disconnect_reason", this.$sessionData.A0G);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_fail_reason", this.$sessionData.A0H);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_connect_fail_reason", this.$sessionData.A0F);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_sequence_state", this.$sessionData.A0I);
            long j2 = C0E5.A03.A00;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "client_time_s", jCurrentTimeMillis2 / 1000);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "last_active_time_gap_s", j2 > 0 ? (jCurrentTimeMillis2 - j2) / 1000 : 0L);
        } else if (this.$instanceKey == 2) {
            C1T6 c1t6 = this.$sessionData;
            int i3 = c1t6.A07 + 1;
            c1t6.A07 = i3;
            C1T5 c1t5 = this.this$0;
            if (i3 <= 15) {
                C1T5.A01(c1t5).markerPoint(729363290, this.$instanceKey, AbstractC10760Rg.A0V("connecting_", this.$sessionData.A07));
            }
        } else {
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "new_start_reason", this.$reason);
            if (this.$stateChangeSource != null) {
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "new_connect_change_source", this.$stateChangeSource);
            }
            if (this.$stateChangeReason != null) {
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "new_connect_change_reason", this.$stateChangeReason);
            }
            C1T5.A09(this.$sessionData, this.this$0, "cancel_due_to_overlap_request", this.$instanceKey);
            C1T5.A01(this.this$0).markerStart(729363290, this.$instanceKey, false);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "pre_start_sequence_step_count", this.$sessionData.A07);
            C1T5.A07(this.$sessionData);
            this.$sessionData.A07++;
            C1T5.A01(this.this$0).markerPoint(729363290, this.$instanceKey, AbstractC10760Rg.A0V("connecting_", this.$sessionData.A07));
            i = this.$instanceKey;
            String str22 = "transport";
            if (i != 1) {
            }
            quickPerformanceLoggerA01.markerAnnotate(729363290, i2, str22, str);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "instrumentation_version", "6");
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "start_reason", this.$reason);
            if (this.$sessionData.A0E != null) {
            }
            if (this.$stateChangeSource != null) {
            }
            if (this.$stateChangeReason != null) {
            }
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "is_xplat_mqtt_v2", true);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "connection_count", this.$sessionData.A01);
            if (this.$sessionData.A0J != null) {
            }
            C56902gk.A00.A02(this.$fbUserSession, (C1GO) this.this$0.A02.A00.get(), (FbNetworkManager) this.this$0.A05.A00.get(), C1T5.A01(this.this$0), 729363290, this.$instanceKey);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_disconnect_reason", this.$sessionData.A0G);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_fail_reason", this.$sessionData.A0H);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_connect_fail_reason", this.$sessionData.A0F);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "prev_sequence_state", this.$sessionData.A0I);
            long j22 = C0E5.A03.A00;
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "client_time_s", jCurrentTimeMillis22 / 1000);
            C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, "last_active_time_gap_s", j22 > 0 ? (jCurrentTimeMillis22 - j22) / 1000 : 0L);
        }
        return C0Es.A00;
    }
}
