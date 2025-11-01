package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.3bw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74833bw extends C0RQ implements Function0 {
    public final /* synthetic */ int $instanceKey;
    public final /* synthetic */ boolean $isInitSync;
    public final /* synthetic */ C1T6 $sessionData;
    public final /* synthetic */ int $syncStatus;
    public final /* synthetic */ C1T5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74833bw(C1T6 c1t6, C1T5 c1t5, int i, int i2, boolean z) {
        super(0);
        this.this$0 = c1t5;
        this.$instanceKey = i;
        this.$sessionData = c1t6;
        this.$isInitSync = z;
        this.$syncStatus = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1T5 c1t5 = this.this$0;
        if (C1T5.A01(c1t5).isMarkerOn(729363290, this.$instanceKey)) {
            int i = this.$sessionData.A02;
            C1T5 c1t52 = this.this$0;
            if (i < 5) {
                C1T5.A01(c1t52).markerAnnotate(729363290, this.$instanceKey, AbstractC10760Rg.A0V("mailbox_sync_is_init_", this.$sessionData.A02 + 1), this.$isInitSync ? 1 : 0);
                C1T5.A01(this.this$0).markerAnnotate(729363290, this.$instanceKey, AbstractC10760Rg.A0V("mailbox_sync_status_", this.$sessionData.A02 + 1), this.$syncStatus);
                C1T5.A01(this.this$0).markerPoint(729363290, this.$instanceKey, AbstractC10760Rg.A0V("mailbox_sync_started_", this.$sessionData.A02 + 1));
            }
        }
        return C0Es.A00;
    }
}
