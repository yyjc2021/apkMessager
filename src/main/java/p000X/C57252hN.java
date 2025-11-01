package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2hN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57252hN extends C0RQ implements Function0 {
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ int $pagingProgress;
    public final /* synthetic */ int $pagingTotal;
    public final /* synthetic */ C1T6 $sessionData;
    public final /* synthetic */ C1T5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57252hN(C1T6 c1t6, C1T5 c1t5, int i, int i2, int i3) {
        super(0);
        this.this$0 = c1t5;
        this.$instanceKey = i;
        this.$sessionData = c1t6;
        this.$pagingProgress = i2;
        this.$pagingTotal = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (C1T5.A01(this.this$0).isMarkerOn(729363290, this.$instanceKey)) {
            C1T6 c1t6 = this.$sessionData;
            int i = c1t6.A02 + 1;
            c1t6.A02 = i;
            C1T5 c1t5 = this.this$0;
            if (i <= 5) {
                C1T5.A01(c1t5).markerPoint(729363290, this.$instanceKey, AbstractC10760Rg.A0V("mailbox_sync_completed_", this.$sessionData.A02));
                QuickPerformanceLogger quickPerformanceLoggerA01 = C1T5.A01(this.this$0);
                int i2 = this.$instanceKey;
                String strA0V = AbstractC10760Rg.A0V("time_since_last_open_noti_recv_ms_", this.$sessionData.A02);
                C31451Su c31451Su = (C31451Su) this.this$0.A07.A00.get();
                quickPerformanceLoggerA01.markerAnnotate(729363290, i2, strA0V, c31451Su.A00 == 0 ? -1L : C273418w.A01(c31451Su.A02) - c31451Su.A00);
            }
            C1T6 c1t62 = this.$sessionData;
            c1t62.A03 += this.$pagingProgress;
            c1t62.A04 += this.$pagingTotal;
        }
        return C0Es.A00;
    }
}
