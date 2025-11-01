package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.3nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79913nR extends C0RQ implements Function0 {
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ long $messageCount;
    public final /* synthetic */ long $notificationCount;
    public final /* synthetic */ long $receiptCount;
    public final /* synthetic */ C1T6 $sessionData;
    public final /* synthetic */ long $totalCount;
    public final /* synthetic */ C1T5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C79913nR(C1T6 c1t6, C1T5 c1t5, int i, long j, long j2, long j3, long j4) {
        super(0);
        this.this$0 = c1t5;
        this.$instanceKey = i;
        this.$sessionData = c1t6;
        this.$totalCount = j;
        this.$messageCount = j2;
        this.$receiptCount = j3;
        this.$notificationCount = j4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (C1T5.A01(this.this$0).isMarkerOn(729363290, this.$instanceKey)) {
            int i = this.$sessionData.A00;
            C1T5 c1t5 = this.this$0;
            if (i < 5) {
                C1T5.A01(c1t5).markerPoint(729363290, this.$instanceKey, AbstractC10760Rg.A0V("act_sync_preview_", this.$sessionData.A00 + 1));
            }
            C1T6 c1t6 = this.$sessionData;
            c1t6.A0B += this.$totalCount;
            c1t6.A08 += this.$messageCount;
            c1t6.A0A += this.$receiptCount;
            c1t6.A09 += this.$notificationCount;
        }
        return C0Es.A00;
    }
}
