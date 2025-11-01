package p000X;

import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.PowerManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74863bz extends C0RQ implements Function0 {
    public final /* synthetic */ String $artilleryTraceId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ String $notifType;
    public final /* synthetic */ Integer $priority;
    public final /* synthetic */ Integer $priorityDiff;
    public final /* synthetic */ C1T2 $sessionData;
    public final /* synthetic */ String $source;
    public final /* synthetic */ C1T1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74863bz(FbUserSession fbUserSession, C1T2 c1t2, C1T1 c1t1, Integer num, Integer num2, String str, String str2, String str3, int i) {
        super(0);
        this.$sessionData = c1t2;
        this.this$0 = c1t1;
        this.$instanceKey = i;
        this.$artilleryTraceId = str;
        this.$notifType = str2;
        this.$priority = num;
        this.$priorityDiff = num2;
        this.$source = str3;
        this.$fbUserSession = fbUserSession;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1T2 c1t2 = this.$sessionData;
        c1t2.A01++;
        c1t2.A02++;
        if (C1T1.A05(this.this$0, this.$instanceKey)) {
            if (this.$sessionData.A01 <= 5) {
                C1T1.A00(this.this$0).markerPoint(729351308, this.$instanceKey, AbstractC10760Rg.A0V("notification_received_", this.$sessionData.A01));
            }
            String strA0b = this.$artilleryTraceId;
            if (strA0b != null) {
                C1T2 c1t22 = this.$sessionData;
                String str = c1t22.A05;
                if (str != null) {
                    strA0b = AbstractC10760Rg.A0b(str, strA0b, ',');
                }
                c1t22.A05 = strA0b;
            }
        } else {
            C1T1.A00(this.this$0).markerStart(729351308, this.$instanceKey, false);
            C1T1.A00(this.this$0).markerPoint(729351308, this.$instanceKey, AbstractC10760Rg.A0V("notification_received_", this.$sessionData.A01));
            this.$sessionData.A05 = this.$artilleryTraceId;
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "instrumentation_version", "4");
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "noti_type", this.$notifType);
            QuickPerformanceLogger quickPerformanceLoggerA00 = C1T1.A00(this.this$0);
            int i = this.$instanceKey;
            Integer num = this.$priority;
            quickPerformanceLoggerA00.markerAnnotate(729351308, i, "priority", num != null ? num.toString() : null);
            QuickPerformanceLogger quickPerformanceLoggerA002 = C1T1.A00(this.this$0);
            int i2 = this.$instanceKey;
            Integer num2 = this.$priorityDiff;
            quickPerformanceLoggerA002.markerAnnotate(729351308, i2, AbstractC76793hO.A00(41), num2 != null ? num2.toString() : null);
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "noti_source", this.$source);
            QuickPerformanceLogger quickPerformanceLoggerA003 = C1T1.A00(this.this$0);
            int i3 = this.$instanceKey;
            quickPerformanceLoggerA003.markerAnnotate(729351308, i3, "instanceKey", i3);
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "notification_prev_lifetime_count", this.$sessionData.A02 - 1);
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "start_connection_state", this.$sessionData.A07);
            C56902gk.A00.A02(this.$fbUserSession, (C1GO) C273418w.A0D(this.this$0.A06), (FbNetworkManager) C273418w.A0D(this.this$0.A07), C1T1.A00(this.this$0), 729351308, this.$instanceKey);
            QuickPerformanceLogger quickPerformanceLoggerA004 = C1T1.A00(this.this$0);
            int i4 = this.$instanceKey;
            ActivityManager activityManager = (ActivityManager) C273418w.A0D(this.this$0.A05);
            Context context = this.this$0.A03;
            C24750yX.A0C(context);
            FbNetworkManager fbNetworkManager = (FbNetworkManager) C273418w.A0D(this.this$0.A07);
            C24750yX.A0G(quickPerformanceLoggerA004, 1);
            C18O.A1O(activityManager, 4, fbNetworkManager);
            quickPerformanceLoggerA004.markerAnnotate(729351308, i4, "doze_mode", fbNetworkManager.A0U());
            quickPerformanceLoggerA004.markerAnnotate(729351308, i4, AbstractC93724aA.A00(1493), fbNetworkManager.A0V());
            Object systemService = context.getSystemService("usagestats");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
            quickPerformanceLoggerA004.markerAnnotate(729351308, i4, AbstractC93724aA.A00(1556), activityManager.isBackgroundRestricted());
            quickPerformanceLoggerA004.markerAnnotate(729351308, i4, AbstractC93724aA.A00(470), ((UsageStatsManager) systemService).getAppStandbyBucket());
            C24750yX.A0K(context.getSystemService("power"), "null cannot be cast to non-null type android.os.PowerManager");
            quickPerformanceLoggerA004.markerAnnotate(729351308, i4, AbstractC93724aA.A00(993), !((PowerManager) r1).isIgnoringBatteryOptimizations(context.getPackageName()));
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "last_sync_time", this.$sessionData.A04);
            C1T1.A00(this.this$0).markerAnnotate(729351308, this.$instanceKey, "last_connected_time", this.$sessionData.A03);
        }
        return C0Es.A00;
    }
}
