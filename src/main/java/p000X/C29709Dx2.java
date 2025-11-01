package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx2 */
/* loaded from: classes6.dex */
public final class C29709Dx2 extends C0RQ implements Function1 {
    public final /* synthetic */ C1GB $fandomIntegrationComponent;
    public final /* synthetic */ C1075453g $hasLoggedVisible;
    public final /* synthetic */ boolean $shouldCreateChannelsQuickReplyItems;
    public final /* synthetic */ C1512972b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29709Dx2(C1GB c1gb, C1075453g c1075453g, C1512972b c1512972b, boolean z) {
        super(1);
        this.$hasLoggedVisible = c1075453g;
        this.$fandomIntegrationComponent = c1gb;
        this.$shouldCreateChannelsQuickReplyItems = z;
        this.this$0 = c1512972b;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (!AbstractC22360AkL.A1X(this.$hasLoggedVisible) && this.$fandomIntegrationComponent != null && this.$shouldCreateChannelsQuickReplyItems) {
            this.$hasLoggedVisible.A00();
            C22369AkV.A03(CO7.A0Y, AbstractC165607oQ.A12(this.this$0.A01), 357, 2, 181, 3);
        }
        return C0Es.A00;
    }
}
