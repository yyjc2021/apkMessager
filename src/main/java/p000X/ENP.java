package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class ENP extends C0RQ implements Function0 {
    public final /* synthetic */ String $error;
    public final /* synthetic */ String $pushId;
    public final /* synthetic */ String $pushIdType;
    public final /* synthetic */ AbstractC22375Akb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ENP(AbstractC22375Akb abstractC22375Akb, String str, String str2, String str3) {
        super(0);
        this.this$0 = abstractC22375Akb;
        this.$error = str;
        this.$pushId = str2;
        this.$pushIdType = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AbstractC22375Akb abstractC22375Akb = this.this$0;
        int i = abstractC22375Akb.A04;
        if (i <= 5) {
            abstractC22375Akb.A0D.markerPoint(729355407, AbstractC10760Rg.A0P(this.$error, '_', i));
        }
        this.this$0.A0D.markerAnnotate(729355407, "push_id", this.$pushId);
        this.this$0.A0D.markerAnnotate(729355407, "push_id_type", this.$pushIdType);
        this.this$0.A0D.markerAnnotate(729355407, "last_push_payload_error", this.$error);
        return C0Es.A00;
    }
}
