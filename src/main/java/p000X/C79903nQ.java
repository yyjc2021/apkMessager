package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.3nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79903nQ extends C0RQ implements Function0 {
    public final /* synthetic */ long $messageCount;
    public final /* synthetic */ long $notificationCount;
    public final /* synthetic */ long $receiptCount;
    public final /* synthetic */ long $totalCount;
    public final /* synthetic */ C1T1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C79903nQ(C1T1 c1t1, long j, long j2, long j3, long j4) {
        super(0);
        this.this$0 = c1t1;
        this.$totalCount = j;
        this.$messageCount = j2;
        this.$receiptCount = j3;
        this.$notificationCount = j4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = 0;
        Integer[] numArr = {1, 2};
        do {
            int iIntValue = numArr[i].intValue();
            if (C1T1.A05(this.this$0, iIntValue)) {
                C1T1.A00(this.this$0).markerPoint(729351308, iIntValue, "act_preview_notification");
                C1T1.A00(this.this$0).markerAnnotate(729351308, iIntValue, "act_preview_total_count", this.$totalCount);
                C1T1.A00(this.this$0).markerAnnotate(729351308, iIntValue, "act_preview_message_count", this.$messageCount);
                C1T1.A00(this.this$0).markerAnnotate(729351308, iIntValue, "act_preview_receipt_count", this.$receiptCount);
                C1T1.A00(this.this$0).markerAnnotate(729351308, iIntValue, "act_preview_notification_count", this.$notificationCount);
            }
            i++;
        } while (i < 2);
        return C0Es.A00;
    }
}
