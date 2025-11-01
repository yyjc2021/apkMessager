package p000X;

import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2hG */
/* loaded from: classes2.dex */
public final class C57182hG extends C0RQ implements Function0 {
    public final /* synthetic */ String $dialerResolverType;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ String $lastDialerRefreshResolverType;
    public final /* synthetic */ List $resolvedIps;
    public final /* synthetic */ int $resolverType;
    public final /* synthetic */ long $timeNsElapsedSinceLastUpdate;
    public final /* synthetic */ boolean $usedDialer;
    public final /* synthetic */ AbstractC63262tc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57182hG(AbstractC63262tc abstractC63262tc, String str, String str2, String str3, List list, int i, long j, boolean z) {
        super(0);
        this.this$0 = abstractC63262tc;
        this.$resolverType = i;
        this.$timeNsElapsedSinceLastUpdate = j;
        this.$usedDialer = z;
        this.$dialerResolverType = str;
        this.$lastDialerRefreshResolverType = str2;
        this.$resolvedIps = list;
        this.$errorMsg = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.this$0.A04.markerAnnotate(729361873, 1, "resolver_type", this.$resolverType);
        this.this$0.A04.markerAnnotate(729361873, 1, "time_ns_elapsed_since_last_update", this.$timeNsElapsedSinceLastUpdate);
        this.this$0.A04.markerAnnotate(729361873, 1, "used_dialer", this.$usedDialer);
        this.this$0.A04.markerAnnotate(729361873, 1, "dialer_resolver_type", this.$dialerResolverType);
        this.this$0.A04.markerAnnotate(729361873, 1, "last_dialer_refresh_resolver_type", this.$lastDialerRefreshResolverType);
        this.this$0.A04.markerAnnotate(729361873, 1, "is_background", BackgroundStartupDetector.Companion.A07());
        List list = this.$resolvedIps;
        QuickPerformanceLogger quickPerformanceLogger = this.this$0.A04;
        if (list != null) {
            quickPerformanceLogger.markerAnnotate(729361873, 1, "resolved_ips", list.toString());
            this.this$0.A04.markerAnnotate(729361873, 1, "resolved_ips_count", this.$resolvedIps.size());
            boolean zEquals = this.$resolvedIps.equals(this.this$0.A02);
            QuickPerformanceLogger quickPerformanceLogger2 = this.this$0.A04;
            if (zEquals) {
                quickPerformanceLogger2.markerAnnotate(729361873, 1, "result_changed_from_last", false);
                this.this$0.A04.markerAnnotate(729361873, 1, "order_changed_from_last", false);
            } else {
                quickPerformanceLogger2.markerAnnotate(729361873, 1, "result_changed_from_last", true);
                QuickPerformanceLogger quickPerformanceLogger3 = this.this$0.A04;
                List listA0l = AbstractC12100Xa.A0l(this.$resolvedIps);
                List list2 = this.this$0.A02;
                quickPerformanceLogger3.markerAnnotate(729361873, 1, "order_changed_from_last", listA0l.equals(list2 != null ? AbstractC12100Xa.A0l(list2) : null));
            }
            this.this$0.A04.markerEnd(729361873, 1, (short) 2);
            this.this$0.A02 = this.$resolvedIps;
        } else {
            quickPerformanceLogger.markerAnnotate(729361873, 1, "error_msg", this.$errorMsg);
            this.this$0.A04.markerEnd(729361873, 1, (short) 3);
        }
        return C0Es.A00;
    }
}
