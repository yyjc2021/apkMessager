package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2R0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2R0 extends C0RQ implements Function0 {
    public final /* synthetic */ int $loginType;
    public final /* synthetic */ String $message;
    public final /* synthetic */ String $registrationResult;
    public final /* synthetic */ AbstractC22375Akb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C2R0(AbstractC22375Akb abstractC22375Akb, String str, String str2, int i) {
        super(0);
        this.this$0 = abstractC22375Akb;
        this.$message = str;
        this.$loginType = i;
        this.$registrationResult = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.this$0.A0D.markerPoint(729355407, "chatd_login_complete", this.$message);
        this.this$0.A0D.markerAnnotate(729355407, "chatd_login_type", this.$loginType);
        this.this$0.A0D.markerAnnotate(729355407, "registration_result", this.$registrationResult);
        return C0Es.A00;
    }
}
